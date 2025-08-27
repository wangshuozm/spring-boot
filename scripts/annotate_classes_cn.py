#!/usr/bin/env python3
import os
import re
import sys
from typing import List, Tuple, Optional


JAVA_KOTLIN_ROOTS = [
    os.path.join("module"),
    os.path.join("core"),
    os.path.join("configuration-metadata"),
    os.path.join("loader"),
    os.path.join("platform"),
    os.path.join("cli"),
    os.path.join("buildpack"),
    os.path.join("build-plugin"),
    os.path.join("integration-test"),
    os.path.join("starter"),
    os.path.join("smoke-test"),
    os.path.join("system-test"),
    os.path.join("test-support"),
    os.path.join("documentation"),
]


CN_MARKER = "中文注释-类关系"


def read_file(path: str) -> str:
    with open(path, "r", encoding="utf-8") as f:
        return f.read()


def write_file(path: str, content: str) -> None:
    with open(path, "w", encoding="utf-8") as f:
        f.write(content)


def is_source_file(path: str) -> bool:
    if not (path.endswith(".java") or path.endswith(".kt")):
        return False
    if "/src/main/" not in path.replace("\\", "/"):
        return False
    return True


def extract_package_and_imports(text: str) -> Tuple[Optional[str], List[str]]:
    pkg_match = re.search(r"^\s*package\s+([\w\.]+)\s*;?\s*$", text, re.MULTILINE)
    pkg = pkg_match.group(1) if pkg_match else None
    imports = re.findall(r"^\s*import\s+([\w\.\*]+)\s*;?\s*$", text, re.MULTILINE)
    return pkg, imports


def simple_name(fqcn: str) -> str:
    return fqcn.split(".")[-1]


def filter_related_imports(pkg: Optional[str], imports: List[str], limit: int = 8) -> List[str]:
    if not imports:
        return []
    project_roots = [
        "org.springframework.boot",
        "org.springframework",
        "reactor",
        "io.micrometer",
        "com.fasterxml.jackson",
    ]
    filtered = []
    for imp in imports:
        if imp.endswith(".*"):
            continue
        if any(imp.startswith(root) for root in project_roots):
            filtered.append(simple_name(imp))
    # De-duplicate while preserving order
    seen = set()
    unique = []
    for name in filtered:
        if name not in seen:
            seen.add(name)
            unique.append(name)
    return unique[:limit]


def find_top_level_class_regions(text: str, is_kotlin: bool) -> List[Tuple[int, str, str]]:
    """
    Returns a list of tuples: (open_brace_index, insert_indent_str, declaration_snippet)
    where open_brace_index is the index just after '{' that starts the class body.
    insert_indent_width is the number of whitespace characters to indent inside the class, inferred from the next line.
    declaration_snippet is the text from class keyword to the opening brace, used to parse relationships.
    Only top-level declarations are returned (brace depth == 0 before declaration).
    """
    results: List[Tuple[int, str, str]] = []
    # Tokenize by lines to track depth safely
    depth = 0
    idx = 0
    length = len(text)
    # Precompile patterns
    if is_kotlin:
        decl_re = re.compile(r"^(\s*)(?:public\s+|internal\s+|private\s+|protected\s+)?(?:sealed\s+|data\s+|abstract\s+|open\s+|final\s+)?(class|interface|object|enum)\s+([A-Za-z_][A-Za-z0-9_]*)", re.MULTILINE)
    else:
        decl_re = re.compile(r"^(\s*)(?:public\s+|protected\s+|private\s+)?(?:abstract\s+|final\s+)?(class|interface|enum)\s+([A-Za-z_][A-Za-z0-9_]*)", re.MULTILINE)

    # Quick scan for candidate declarations, then verify top-level by counting braces up to match
    for m in decl_re.finditer(text):
        start = m.start()
        # Count braces before start to determine top-level
        prefix = text[:start]
        depth = 0
        in_str = False
        escape = False
        for ch in prefix:
            if ch == "\\" and not escape:
                escape = True
                continue
            if ch in ('"', "'") and not escape:
                in_str = not in_str
            escape = False
            if in_str:
                continue
            if ch == '{':
                depth += 1
            elif ch == '}':
                depth -= 1
        if depth != 0:
            continue  # Not top-level

        # Find the opening brace for this declaration
        brace_idx = text.find('{', start)
        if brace_idx == -1:
            continue

        # Determine insert indentation by inspecting the next non-empty line after the brace
        after_brace_idx = brace_idx + 1
        # Find the beginning of the line after '{'
        next_newline = text.find('\n', after_brace_idx)
        # Compute indent from the next line's leading whitespace (preserve tabs vs spaces)
        insert_indent_str = "\t"  # default to a single tab per repo .editorconfig
        # Try to infer indentation width using the first non-empty line inside class
        inner_segment = text[after_brace_idx: after_brace_idx + 200]
        inner_line_match = re.search(r"\n?(\s*)\S", inner_segment)
        if inner_line_match:
            insert_indent_str = inner_line_match.group(1)

        decl_snippet = text[start:brace_idx]
        results.append((after_brace_idx, insert_indent_str, decl_snippet))

    return results


def parse_relationships_from_declaration(decl: str, is_kotlin: bool) -> Tuple[List[str], List[str]]:
    """Return (extends_list, implements_list) of simple names."""
    extends_list: List[str] = []
    implements_list: List[str] = []
    if is_kotlin:
        # Look for ':' then comma-separated supertypes before '{' or 'where'
        m = re.search(r":\s*([^\{\n]+)", decl)
        if m:
            parts = [p.strip() for p in m.group(1).split(',')]
            for p in parts:
                # Strip constructor calls like Super(...)
                name = re.split(r"\(|\s", p)[0]
                if name:
                    extends_list.append(simple_name(name))
    else:
        m_ext = re.search(r"extends\s+([^\{\n]+)", decl)
        if m_ext:
            first = m_ext.group(1).split()[0].strip(',')
            if first:
                extends_list.append(simple_name(first))
        m_impl = re.search(r"implements\s+([^\{]+)", decl)
        if m_impl:
            impls = [simple_name(x.strip()) for x in m_impl.group(1).split(',') if x.strip()]
            implements_list.extend(impls)
    return extends_list, implements_list


def locate_existing_marker(text: str, insert_pos: int) -> Optional[Tuple[int, int]]:
    """If the marker exists immediately after the class opening brace, return (start, end) indices of the comment block, else None."""
    window_start = insert_pos
    window_end = min(len(text), insert_pos + 800)
    window = text[window_start:window_end]
    rel_start = window.find("/* " + CN_MARKER)
    if rel_start == -1:
        return None
    start_idx = window_start + rel_start
    # Find the end of the comment block '*/'
    rel_end = window.find("*/", rel_start)
    if rel_end == -1:
        return None
    end_idx = window_start + rel_end + 2
    return (start_idx, end_idx)


def build_comment(class_name: str, extends_list: List[str], implements_list: List[str], related_imports: List[str], indent: str) -> str:
    extends_str = ", ".join(extends_list) if extends_list else "无"
    implements_str = ", ".join(implements_list) if implements_list else "无"
    related_str = ", ".join(related_imports) if related_imports else "无"
    lines = [
        f"{indent}/* {CN_MARKER}",
        f"{indent}- 类名: {class_name}",
        f"{indent}- 继承: {extends_str}",
        f"{indent}- 实现/混入: {implements_str}",
        f"{indent}- 关联类型: {related_str}",
        f"{indent}- 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。",
        f"{indent}*/\n",
    ]
    return "\n".join(lines)


def normalize_comment_indentation(text: str, comment_start: int, comment_end: int, desired_indent: str) -> str:
    """Re-indent the comment block lines to the desired_indent string."""
    comment_block = text[comment_start:comment_end]
    lines = comment_block.splitlines()
    # Trim existing leading whitespace on each line, then prefix desired indent
    normalized_lines = []
    for line in lines:
        stripped = line.lstrip(" \t")
        normalized_lines.append(desired_indent + stripped)
    normalized = "\n".join(normalized_lines)
    return text[:comment_start] + normalized + text[comment_end:]


def annotate_file(path: str) -> bool:
    text = read_file(path)
    is_kotlin = path.endswith(".kt")
    pkg, imports = extract_package_and_imports(text)
    related_imports = filter_related_imports(pkg, imports)

    # Find top-level classes/interfaces/enums
    regions = find_top_level_class_regions(text, is_kotlin)
    if not regions:
        return False

    modified = False
    new_text = text
    # Process in reverse order of positions to keep indices valid
    for after_brace_idx, indent_str, decl in sorted(regions, key=lambda x: x[0], reverse=True):
        # Extract class name
        m_name = re.search(r"\b(class|interface|enum|object)\s+([A-Za-z_][A-Za-z0-9_]*)", decl)
        class_name = m_name.group(2) if m_name else "(Unknown)"
        extends_list, implements_list = parse_relationships_from_declaration(decl, is_kotlin)

        existing = locate_existing_marker(new_text, after_brace_idx)
        if existing:
            # Normalize indentation of existing comment block
            start_idx, end_idx = existing
            adjusted = normalize_comment_indentation(new_text, start_idx, end_idx, indent_str)
            if adjusted != new_text:
                new_text = adjusted
                modified = True
            continue

        # Determine indentation string exactly as detected
        indent = indent_str
        comment = build_comment(class_name, extends_list, implements_list, related_imports, indent)
        new_text = new_text[:after_brace_idx] + comment + new_text[after_brace_idx:]
        modified = True

    if modified:
        write_file(path, new_text)
    return modified


def main() -> int:
    project_root = os.getcwd()
    changed_count = 0
    scanned_count = 0
    for root in JAVA_KOTLIN_ROOTS:
        abs_root = os.path.join(project_root, root)
        if not os.path.isdir(abs_root):
            continue
        for dirpath, dirnames, filenames in os.walk(abs_root):
            # Only process src/main
            norm = dirpath.replace("\\", "/")
            if "/src/main/" not in norm:
                continue
            for filename in filenames:
                if not (filename.endswith(".java") or filename.endswith(".kt")):
                    continue
                path = os.path.join(dirpath, filename)
                if not is_source_file(path):
                    continue
                scanned_count += 1
                try:
                    if annotate_file(path):
                        changed_count += 1
                except Exception as e:
                    print(f"[WARN] Failed to annotate {path}: {e}")
    print(f"Scanned files: {scanned_count}, Modified files: {changed_count}")
    return 0


if __name__ == "__main__":
    sys.exit(main())

