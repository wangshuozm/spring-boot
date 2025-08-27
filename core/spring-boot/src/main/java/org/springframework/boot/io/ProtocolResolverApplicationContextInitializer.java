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

package org.springframework.boot.io;

import java.util.List;

import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.io.ProtocolResolver;
import org.springframework.core.io.support.SpringFactoriesLoader;

/**
 * {@link ApplicationContextInitializer} that adds all {@link ProtocolResolver
 * ProtocolResolvers} registered in a {@code spring.factories} file.
 *
 * @author Scott Frederick
 */
class ProtocolResolverApplicationContextInitializer
		implements ApplicationContextInitializer<ConfigurableApplicationContext> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: ProtocolResolverApplicationContextInitializer
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: ApplicationContextInitializer<ConfigurableApplicationContext>
	 *
	 * - 关联类型: ApplicationContextInitializer, ConfigurableApplicationContext,
	 * ProtocolResolver, SpringFactoriesLoader
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: ProtocolResolverApplicationContextInitializer - 继承: 无 - 实现/混入:
	 * ApplicationContextInitializer < ConfigurableApplicationContext> - 关联类型:
	 * ApplicationContextInitializer, ConfigurableApplicationContext, ProtocolResolver,
	 * SpringFactoriesLoader - 说明: 该类通过继承/ 实现与相关类型建立关系， 且在成员/ 方法中组合使用导入类型。
	 */

	@Override
	public void initialize(ConfigurableApplicationContext applicationContext) {
		SpringFactoriesLoader loader = SpringFactoriesLoader
			.forDefaultResourceLocation(applicationContext.getClassLoader());
		List<ProtocolResolver> protocolResolvers = loader.load(ProtocolResolver.class);
		protocolResolvers.forEach(applicationContext::addProtocolResolver);
	}

}
