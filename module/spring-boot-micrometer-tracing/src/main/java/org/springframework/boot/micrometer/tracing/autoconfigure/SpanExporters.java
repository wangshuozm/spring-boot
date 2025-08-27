/*
 * Copyright 2012-present the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.boot.micrometer.tracing.autoconfigure;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Spliterator;

import io.opentelemetry.sdk.trace.export.SpanExporter;

import org.springframework.util.Assert;

/**
 * A collection of {@link SpanExporter span exporters}.
 *
 * @author Moritz Halbritter
 * @since 4.0.0
 */
@FunctionalInterface
public interface SpanExporters extends Iterable<SpanExporter> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: SpanExporters
	 *
	 * - 继承: Iterable<SpanExporter>
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: Assert
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: SpanExporters - 继承: Iterable<SpanExporter> - 实现/混入: 无 - 关联类型: Assert
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	/**
	 * Returns the list of {@link SpanExporter span exporters}.
	 * @return the list of span exporters
	 */
	List<SpanExporter> list();

	@Override
	default Iterator<SpanExporter> iterator() {
		return list().iterator();
	}

	@Override
	default Spliterator<SpanExporter> spliterator() {
		return list().spliterator();
	}

	/**
	 * Constructs a {@link SpanExporters} instance with the given {@link SpanExporter span
	 * exporters}.
	 * @param spanExporters the span exporters
	 * @return the constructed {@link SpanExporters} instance
	 */
	static SpanExporters of(SpanExporter... spanExporters) {
		return of(Arrays.asList(spanExporters));
	}

	/**
	 * Constructs a {@link SpanExporters} instance with the given list of
	 * {@link SpanExporter span exporters}.
	 * @param spanExporters the list of span exporters
	 * @return the constructed {@link SpanExporters} instance
	 */
	static SpanExporters of(Collection<? extends SpanExporter> spanExporters) {
		Assert.notNull(spanExporters, "'spanExporters' must not be null");
		List<SpanExporter> copy = List.copyOf(spanExporters);
		return () -> copy;
	}

}
