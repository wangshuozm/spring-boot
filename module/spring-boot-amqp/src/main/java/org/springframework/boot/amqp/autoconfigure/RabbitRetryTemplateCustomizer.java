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

package org.springframework.boot.amqp.autoconfigure;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.listener.AbstractMessageListenerContainer;
import org.springframework.retry.support.RetryTemplate;

/**
 * Callback interface that can be used to customize a {@link RetryTemplate} used as part
 * of the Rabbit infrastructure.
 *
 * @author Stephane Nicoll
 * @since 4.0.0
 */
@FunctionalInterface
public interface RabbitRetryTemplateCustomizer {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: RabbitRetryTemplateCustomizer
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: RabbitTemplate, AbstractMessageListenerContainer, RetryTemplate
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: RabbitRetryTemplateCustomizer - 继承: 无 - 实现/混入: 无 - 关联类型:
	 * RabbitTemplate, AbstractMessageListenerContainer, RetryTemplate - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/ 方法中组合使用导入类型。
	 */

	/**
	 * Callback to customize a {@link RetryTemplate} instance used in the context of the
	 * specified {@link Target}.
	 * @param target the {@link Target} of the retry template
	 * @param retryTemplate the template to customize
	 */
	void customize(Target target, RetryTemplate retryTemplate);

	/**
	 * Define the available target for a {@link RetryTemplate}.
	 */
	enum Target {

		/**
		 * {@link RabbitTemplate} target.
		 */
		SENDER,

		/**
		 * {@link AbstractMessageListenerContainer} target.
		 */
		LISTENER

	}

}
