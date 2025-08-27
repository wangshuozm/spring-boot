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

package org.springframework.boot.servlet.actuate.mappings;

import java.util.Collections;
import java.util.List;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletContext;
import org.jspecify.annotations.Nullable;

import org.springframework.aot.hint.BindingReflectionHintsRegistrar;
import org.springframework.aot.hint.RuntimeHints;
import org.springframework.aot.hint.RuntimeHintsRegistrar;
import org.springframework.boot.actuate.web.mappings.MappingDescriptionProvider;
import org.springframework.boot.servlet.actuate.mappings.ServletsMappingDescriptionProvider.ServletsMappingDescriptionProviderRuntimeHints;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ImportRuntimeHints;
import org.springframework.util.Assert;
import org.springframework.web.context.WebApplicationContext;

/**
 * A {@link MappingDescriptionProvider} that describes that mappings of any {@link Servlet
 * Servlets} registered with a {@link ServletContext}.
 *
 * @author Andy Wilkinson
 * @since 4.0.0
 */
@ImportRuntimeHints(ServletsMappingDescriptionProviderRuntimeHints.class)
public class ServletsMappingDescriptionProvider implements MappingDescriptionProvider {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: ServletsMappingDescriptionProvider
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: MappingDescriptionProvider
	 *
	 * - 关联类型: BindingReflectionHintsRegistrar, RuntimeHints, RuntimeHintsRegistrar,
	 * MappingDescriptionProvider, ServletsMappingDescriptionProviderRuntimeHints,
	 * ApplicationContext, ImportRuntimeHints, Assert
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: ServletsMappingDescriptionProvider - 继承: 无 - 实现/混入:
	 * MappingDescriptionProvider - 关联类型: BindingReflectionHintsRegistrar, RuntimeHints,
	 * RuntimeHintsRegistrar, MappingDescriptionProvider,
	 * ServletsMappingDescriptionProviderRuntimeHints, ApplicationContext,
	 * ImportRuntimeHints, Assert - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	@Override
	public List<ServletRegistrationMappingDescription> describeMappings(ApplicationContext context) {
		if (context instanceof WebApplicationContext webApplicationContext) {
			ServletContext servletContext = webApplicationContext.getServletContext();
			Assert.state(servletContext != null, "'servletContext' must not be null");
			return servletContext.getServletRegistrations()
				.values()
				.stream()
				.map(ServletRegistrationMappingDescription::new)
				.toList();
		}
		return Collections.emptyList();
	}

	@Override
	public String getMappingName() {
		return "servlets";
	}

	static class ServletsMappingDescriptionProviderRuntimeHints implements RuntimeHintsRegistrar {

		private final BindingReflectionHintsRegistrar bindingRegistrar = new BindingReflectionHintsRegistrar();

		@Override
		public void registerHints(RuntimeHints hints, @Nullable ClassLoader classLoader) {
			this.bindingRegistrar.registerReflectionHints(hints.reflection(),
					ServletRegistrationMappingDescription.class);
		}

	}

}
