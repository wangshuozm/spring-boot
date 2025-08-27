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

package org.springframework.boot.test.autoconfigure.webservices.client;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

import org.springframework.boot.context.TypeExcludeFilter;
import org.springframework.boot.test.autoconfigure.filter.StandardAnnotationCustomizableTypeExcludeFilter;

/**
 * {@link TypeExcludeFilter} for {@link WebServiceClientTest @WebServiceClientTest}.
 *
 * @author Dmytro Nosan
 * @since 2.3.0
 */
public final class WebServiceClientExcludeFilter
		extends StandardAnnotationCustomizableTypeExcludeFilter<WebServiceClientTest> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: WebServiceClientExcludeFilter
	 *
	 * - 继承: StandardAnnotationCustomizableTypeExcludeFilter<WebServiceClientTest>
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: TypeExcludeFilter, StandardAnnotationCustomizableTypeExcludeFilter
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释- 类关系 - 类名: WebServiceClientExcludeFilter - 继承:
	 * StandardAnnotationCustomizableTypeExcludeFilter < WebServiceClientTest> - 实现/混入: 无
	 * - 关联类型: TypeExcludeFilter, StandardAnnotationCustomizableTypeExcludeFilter - 说明:
	 * 该类通过继承/ 实现与相关类型建立关系 ，且在成员/ 方法中组合使用导入类型。
	 */

	private final Class<?>[] components;

	WebServiceClientExcludeFilter(Class<?> testClass) {
		super(testClass);
		this.components = getAnnotation().getValue("components", Class[].class).orElseGet(() -> new Class<?>[0]);
	}

	@Override
	protected Set<Class<?>> getComponentIncludes() {
		return new LinkedHashSet<>(Arrays.asList(this.components));
	}

}
