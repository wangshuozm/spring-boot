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

import org.springframework.boot.test.autoconfigure.TestSliceTestContextBootstrapper;
import org.springframework.test.context.MergedContextConfiguration;
import org.springframework.test.context.TestContextBootstrapper;
import org.springframework.test.context.web.WebMergedContextConfiguration;

/**
 * {@link TestContextBootstrapper} for {@link WebMvcTest @WebMvcTest} support.
 *
 * @author Phillip Webb
 * @author Artsiom Yudovin
 * @author Lorenzo Dee
 */
class WebMvcTestContextBootstrapper extends TestSliceTestContextBootstrapper<WebMvcTest> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: WebMvcTestContextBootstrapper
	 *
	 * - 继承: TestSliceTestContextBootstrapper<WebMvcTest>
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: TestSliceTestContextBootstrapper, MergedContextConfiguration,
	 * TestContextBootstrapper, WebMergedContextConfiguration
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: WebMvcTestContextBootstrapper - 继承: TestSliceTestContextBootstrapper
	 * <WebMvcTest> - 实现/混入: 无 - 关联类型: TestSliceTestContextBootstrapper,
	 * MergedContextConfiguration, TestContextBootstrapper, WebMergedContextConfiguration
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/ 方法中组合使用导入类型。
	 */

	@Override
	protected MergedContextConfiguration processMergedContextConfiguration(MergedContextConfiguration mergedConfig) {
		MergedContextConfiguration processedMergedConfiguration = super.processMergedContextConfiguration(mergedConfig);
		return new WebMergedContextConfiguration(processedMergedConfiguration, determineResourceBasePath(mergedConfig));
	}

}
