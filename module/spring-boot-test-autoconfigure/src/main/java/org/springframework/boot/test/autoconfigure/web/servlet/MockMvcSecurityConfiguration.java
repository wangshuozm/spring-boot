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

package org.springframework.boot.test.autoconfigure.web.servlet;

import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.test.context.TestSecurityContextHolder;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.security.web.context.AbstractSecurityWebApplicationInitializer;
import org.springframework.test.web.servlet.request.RequestPostProcessor;
import org.springframework.test.web.servlet.setup.ConfigurableMockMvcBuilder;
import org.springframework.test.web.servlet.setup.MockMvcConfigurerAdapter;
import org.springframework.web.context.WebApplicationContext;

/**
 * Configuration for Spring Security's MockMvc integration.
 *
 * @author Andy Wilkinson
 */
@Configuration(proxyBeanMethods = false)
@ConditionalOnClass(SecurityMockMvcRequestPostProcessors.class)
class MockMvcSecurityConfiguration {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: MockMvcSecurityConfiguration
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: ConditionalOnBean, ConditionalOnClass, Bean, Configuration,
	 * TestSecurityContextHolder, SecurityMockMvcRequestPostProcessors,
	 * AbstractSecurityWebApplicationInitializer, RequestPostProcessor
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: MockMvcSecurityConfiguration - 继承: 无 - 实现/混入: 无 - 关联类型:
	 * ConditionalOnBean, ConditionalOnClass, Bean, Configuration,
	 * TestSecurityContextHolder, SecurityMockMvcRequestPostProcessors,
	 * AbstractSecurityWebApplicationInitializer, RequestPostProcessor - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private static final String DEFAULT_SECURITY_FILTER_NAME = AbstractSecurityWebApplicationInitializer.DEFAULT_FILTER_NAME;

	@Bean
	@ConditionalOnBean(name = DEFAULT_SECURITY_FILTER_NAME)
	SecurityMockMvcBuilderCustomizer securityMockMvcBuilderCustomizer() {
		return new SecurityMockMvcBuilderCustomizer();
	}

	/**
	 * {@link MockMvcBuilderCustomizer} that ensures that requests run with the user in
	 * the {@link TestSecurityContextHolder}.
	 *
	 * @see SecurityMockMvcRequestPostProcessors#testSecurityContext
	 */
	class SecurityMockMvcBuilderCustomizer implements MockMvcBuilderCustomizer {

		/*
		 * 中文注释-类关系
		 *
		 * - 类名: SecurityMockMvcBuilderCustomizer
		 *
		 * - 继承: 无
		 *
		 * - 实现/混入: MockMvcBuilderCustomizer
		 *
		 * - 关联类型: ConditionalOnBean, ConditionalOnClass, Bean, Configuration,
		 * TestSecurityContextHolder, SecurityMockMvcRequestPostProcessors,
		 * AbstractSecurityWebApplicationInitializer, RequestPostProcessor
		 *
		 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
		 *
		 */

		/*
		 * 中文注释-类关系 - 类名: SecurityMockMvcBuilderCustomizer - 继承: 无 - 实现/混入:
		 * MockMvcBuilderCustomizer - 关联类型: ConditionalOnBean, ConditionalOnClass, Bean,
		 * Configuration, TestSecurityContextHolder, SecurityMockMvcRequestPostProcessors,
		 * AbstractSecurityWebApplicationInitializer, RequestPostProcessor - 说明:
		 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
		 */

		@Override
		public void customize(ConfigurableMockMvcBuilder<?> builder) {
			builder.apply(new MockMvcConfigurerAdapter() {

				@Override
				public RequestPostProcessor beforeMockMvcCreated(ConfigurableMockMvcBuilder<?> builder,
						WebApplicationContext context) {
					return SecurityMockMvcRequestPostProcessors.testSecurityContext();
				}

			});
		}

	}

}
