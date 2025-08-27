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

package org.springframework.boot.context.properties.source;

import java.util.List;
import java.util.stream.Stream;

import org.springframework.util.CollectionUtils;

/**
 * A {@link IterableConfigurationPropertySource} supporting name aliases.
 *
 * @author Phillip Webb
 * @author Madhura Bhave
 */
class AliasedIterableConfigurationPropertySource extends AliasedConfigurationPropertySource
		implements IterableConfigurationPropertySource {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: AliasedIterableConfigurationPropertySource
	 *
	 * - 继承: AliasedConfigurationPropertySource
	 *
	 * - 实现/混入: IterableConfigurationPropertySource
	 *
	 * - 关联类型: CollectionUtils
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: AliasedIterableConfigurationPropertySource - 继承:
	 * AliasedConfigurationPropertySource - 实现/混入: IterableConfigurationPropertySource -
	 * 关联类型: CollectionUtils - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	AliasedIterableConfigurationPropertySource(IterableConfigurationPropertySource source,
			ConfigurationPropertyNameAliases aliases) {
		super(source, aliases);
	}

	@Override
	public Stream<ConfigurationPropertyName> stream() {
		return getSource().stream().flatMap(this::addAliases);
	}

	private Stream<ConfigurationPropertyName> addAliases(ConfigurationPropertyName name) {
		Stream<ConfigurationPropertyName> names = Stream.of(name);
		List<ConfigurationPropertyName> aliases = getAliases().getAliases(name);
		if (CollectionUtils.isEmpty(aliases)) {
			return names;
		}
		return Stream.concat(names, aliases.stream());
	}

	@Override
	protected IterableConfigurationPropertySource getSource() {
		return (IterableConfigurationPropertySource) super.getSource();
	}

}
