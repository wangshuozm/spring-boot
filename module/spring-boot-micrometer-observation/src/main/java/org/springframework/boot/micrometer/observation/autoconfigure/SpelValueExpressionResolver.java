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

package org.springframework.boot.micrometer.observation.autoconfigure;

import io.micrometer.common.annotation.ValueExpressionResolver;
import org.jspecify.annotations.Nullable;

import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.SimpleEvaluationContext;
import org.springframework.util.Assert;

/**
 * A {@link Expression SpEL}-based {@link ValueExpressionResolver}.
 *
 * @author Dominique Villard
 */
class SpelValueExpressionResolver implements ValueExpressionResolver {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: SpelValueExpressionResolver
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: ValueExpressionResolver
	 *
	 * - 关联类型: ValueExpressionResolver, Expression, ExpressionParser,
	 * SpelExpressionParser, SimpleEvaluationContext, Assert
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: SpelValueExpressionResolver - 继承: 无 - 实现/混入: ValueExpressionResolver
	 * - 关联类型: ValueExpressionResolver, Expression, ExpressionParser,
	 * SpelExpressionParser, SimpleEvaluationContext, Assert - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final ExpressionParser expressionParser = new SpelExpressionParser();

	@Override
	public String resolve(String expression, @Nullable Object parameter) {
		try {
			SimpleEvaluationContext context = SimpleEvaluationContext.forReadOnlyDataBinding().build();
			Expression expressionToEvaluate = this.expressionParser.parseExpression(expression);
			String value = expressionToEvaluate.getValue(context, parameter, String.class);
			Assert.state(value != null, "'value' must not be null");
			return value;
		}
		catch (Exception ex) {
			throw new IllegalStateException("Unable to evaluate SpEL expression '%s'".formatted(expression), ex);
		}
	}

}
