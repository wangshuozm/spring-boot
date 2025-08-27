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

package org.springframework.boot.test.graphql.tester;

import java.util.List;

import org.jspecify.annotations.Nullable;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.graphql.test.tester.HttpGraphQlTester;
import org.springframework.test.context.ContextConfigurationAttributes;
import org.springframework.test.context.ContextCustomizer;
import org.springframework.test.context.ContextCustomizerFactory;
import org.springframework.test.context.TestContextAnnotationUtils;
import org.springframework.util.ClassUtils;

/**
 * {@link ContextCustomizerFactory} for {@link HttpGraphQlTester}.
 *
 * @author Brian Clozel
 * @see HttpGraphQlTesterContextCustomizer
 */
class HttpGraphQlTesterContextCustomizerFactory implements ContextCustomizerFactory {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: HttpGraphQlTesterContextCustomizerFactory
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: ContextCustomizerFactory
	 *
	 * - 关联类型: SpringBootTest, HttpGraphQlTester, ContextConfigurationAttributes,
	 * ContextCustomizer, ContextCustomizerFactory, TestContextAnnotationUtils, ClassUtils
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: HttpGraphQlTesterContextCustomizerFactory - 继承: 无 - 实现/混入:
	 * ContextCustomizerFactory - 关联类型: SpringBootTest, HttpGraphQlTester,
	 * ContextConfigurationAttributes, ContextCustomizer, ContextCustomizerFactory,
	 * TestContextAnnotationUtils, ClassUtils - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private static final String HTTPGRAPHQLTESTER_CLASS = "org.springframework.graphql.test.tester.HttpGraphQlTester";

	private static final String WEBTESTCLIENT_CLASS = "org.springframework.test.web.reactive.server.WebTestClient";

	@Override
	public @Nullable ContextCustomizer createContextCustomizer(Class<?> testClass,
			List<ContextConfigurationAttributes> configAttributes) {
		SpringBootTest springBootTest = TestContextAnnotationUtils.findMergedAnnotation(testClass,
				SpringBootTest.class);
		return (springBootTest != null && isGraphQlTesterPresent()) ? new HttpGraphQlTesterContextCustomizer() : null;
	}

	private boolean isGraphQlTesterPresent() {
		return ClassUtils.isPresent(WEBTESTCLIENT_CLASS, getClass().getClassLoader())
				&& ClassUtils.isPresent(HTTPGRAPHQLTESTER_CLASS, getClass().getClassLoader());
	}

}
