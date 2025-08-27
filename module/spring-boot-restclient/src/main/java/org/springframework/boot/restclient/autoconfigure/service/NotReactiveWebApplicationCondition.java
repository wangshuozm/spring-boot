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

package org.springframework.boot.restclient.autoconfigure.service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication.Type;
import org.springframework.boot.autoconfigure.condition.NoneNestedConditions;
import org.springframework.boot.autoconfigure.condition.SpringBootCondition;

/**
 * {@link SpringBootCondition} that applies only when running in a non-reactive web
 * application.
 *
 * @author Phillip Webb
 */
class NotReactiveWebApplicationCondition extends NoneNestedConditions {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: NotReactiveWebApplicationCondition
	 *
	 * - 继承: NoneNestedConditions
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: ConditionalOnWebApplication, Type, NoneNestedConditions,
	 * SpringBootCondition
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: NotReactiveWebApplicationCondition - 继承: NoneNestedConditions -
	 * 实现/混入: 无 - 关联类型: ConditionalOnWebApplication, Type, NoneNestedConditions,
	 * SpringBootCondition - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	NotReactiveWebApplicationCondition() {
		super(ConfigurationPhase.PARSE_CONFIGURATION);
	}

	@ConditionalOnWebApplication(type = Type.REACTIVE)
	private static final class ReactiveWebApplication {

	}

}
