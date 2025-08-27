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

package org.springframework.boot.web.server.test.client.reactive;

import java.util.List;

import org.jspecify.annotations.Nullable;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfigurationAttributes;
import org.springframework.test.context.ContextCustomizer;
import org.springframework.test.context.ContextCustomizerFactory;
import org.springframework.test.context.TestContextAnnotationUtils;
import org.springframework.util.ClassUtils;

/**
 * {@link ContextCustomizerFactory} for {@code WebTestClient}.
 *
 * @author Stephane Nicoll
 * @author Andy Wilkinson
 * @author Anugrah Singhal
 */
class WebTestClientContextCustomizerFactory implements ContextCustomizerFactory {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: WebTestClientContextCustomizerFactory
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: ContextCustomizerFactory
	 *
	 * - 关联类型: SpringBootTest, ContextConfigurationAttributes, ContextCustomizer,
	 * ContextCustomizerFactory, TestContextAnnotationUtils, ClassUtils
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: WebTestClientContextCustomizerFactory - 继承: 无 - 实现/混入:
	 * ContextCustomizerFactory - 关联类型: SpringBootTest, ContextConfigurationAttributes,
	 * ContextCustomizer, ContextCustomizerFactory, TestContextAnnotationUtils, ClassUtils
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private static final boolean webClientPresent;

	static {
		ClassLoader loader = WebTestClientContextCustomizerFactory.class.getClassLoader();
		webClientPresent = ClassUtils.isPresent("org.springframework.web.reactive.function.client.WebClient", loader);
	}

	@Override
	public @Nullable ContextCustomizer createContextCustomizer(Class<?> testClass,
			List<ContextConfigurationAttributes> configAttributes) {
		SpringBootTest springBootTest = TestContextAnnotationUtils.findMergedAnnotation(testClass,
				SpringBootTest.class);
		return (springBootTest != null && webClientPresent) ? new WebTestClientContextCustomizer() : null;
	}

}
