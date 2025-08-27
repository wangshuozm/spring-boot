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

package org.springframework.boot.pulsar.autoconfigure;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.jspecify.annotations.Nullable;

import org.springframework.boot.util.LambdaSafe;
import org.springframework.pulsar.config.PulsarContainerFactory;
import org.springframework.pulsar.core.PulsarConsumerFactory;

/**
 * Invokes the available {@link PulsarContainerFactoryCustomizer} instances in the context
 * for a given {@link PulsarConsumerFactory}.
 *
 * @author Chris Bono
 */
class PulsarContainerFactoryCustomizers {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: PulsarContainerFactoryCustomizers
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: LambdaSafe, PulsarContainerFactory, PulsarConsumerFactory
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: PulsarContainerFactoryCustomizers - 继承: 无 - 实现/混入: 无 - 关联类型:
	 * LambdaSafe, PulsarContainerFactory, PulsarConsumerFactory - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final List<PulsarContainerFactoryCustomizer<?>> customizers;

	PulsarContainerFactoryCustomizers(@Nullable List<? extends PulsarContainerFactoryCustomizer<?>> customizers) {
		this.customizers = (customizers != null) ? new ArrayList<>(customizers) : Collections.emptyList();
	}

	/**
	 * Customize the specified {@link PulsarContainerFactory}. Locates all
	 * {@link PulsarContainerFactoryCustomizer} beans able to handle the specified
	 * instance and invoke {@link PulsarContainerFactoryCustomizer#customize} on them.
	 * @param <T> the type of container factory
	 * @param containerFactory the container factory to customize
	 * @return the customized container factory
	 */
	@SuppressWarnings("unchecked")
	<T extends PulsarContainerFactory<?, ?>> T customize(T containerFactory) {
		LambdaSafe.callbacks(PulsarContainerFactoryCustomizer.class, this.customizers, containerFactory)
			.withLogger(PulsarContainerFactoryCustomizers.class)
			.invoke((customizer) -> customizer.customize(containerFactory));
		return containerFactory;
	}

}
