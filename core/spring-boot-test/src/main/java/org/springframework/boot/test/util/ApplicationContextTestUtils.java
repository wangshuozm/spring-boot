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

package org.springframework.boot.test.util;

import org.jspecify.annotations.Nullable;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Application context related test utilities.
 *
 * @author Stephane Nicoll
 * @since 1.4.0
 */
public abstract class ApplicationContextTestUtils {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: ApplicationContextTestUtils
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: ApplicationContext, ConfigurableApplicationContext
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: ApplicationContextTestUtils - 继承: 无 - 实现/混入: 无 - 关联类型:
	 * ApplicationContext, ConfigurableApplicationContext - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/
	 * 方法中组合使用导入类型。
	 */

	/**
	 * Closes this {@link ApplicationContext} and its parent hierarchy if any.
	 * @param context the context to close (can be {@code null})
	 */
	public static void closeAll(@Nullable ApplicationContext context) {
		if (context != null) {
			if (context instanceof ConfigurableApplicationContext configurableContext) {
				configurableContext.close();
			}
			closeAll(context.getParent());
		}
	}

}
