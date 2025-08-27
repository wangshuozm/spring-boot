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

package org.springframework.boot.http.client.autoconfigure.reactive;

import org.springframework.boot.autoconfigure.condition.ConditionOutcome;
import org.springframework.boot.autoconfigure.condition.SpringBootCondition;
import org.springframework.boot.http.client.reactive.ClientHttpConnectorBuilder;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;

/**
 * {@link Condition} that checks that {@link ClientHttpConnectorBuilder} can be detected.
 *
 * @author Phillip Webb
 */
class ConditionalOnClientHttpConnectorBuilderDetection extends SpringBootCondition {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: ConditionalOnClientHttpConnectorBuilderDetection
	 *
	 * - 继承: SpringBootCondition
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: ConditionOutcome, SpringBootCondition, ClientHttpConnectorBuilder,
	 * Condition, ConditionContext, AnnotatedTypeMetadata
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: ConditionalOnClientHttpConnectorBuilderDetection - 继承:
	 * SpringBootCondition - 实现/混入: 无 - 关联类型: ConditionOutcome, SpringBootCondition,
	 * ClientHttpConnectorBuilder, Condition, ConditionContext, AnnotatedTypeMetadata -
	 * 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	@Override
	public ConditionOutcome getMatchOutcome(ConditionContext context, AnnotatedTypeMetadata metadata) {
		try {
			ClientHttpConnectorBuilder.detect(context.getClassLoader());
			return ConditionOutcome.match("Detected ClientHttpConnectorBuilder");
		}
		catch (IllegalStateException ex) {
			return ConditionOutcome.noMatch("Unable to detect ClientHttpConnectorBuilder");
		}
	}

}
