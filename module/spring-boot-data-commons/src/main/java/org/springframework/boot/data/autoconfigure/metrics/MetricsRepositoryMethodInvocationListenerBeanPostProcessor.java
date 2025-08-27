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

package org.springframework.boot.data.autoconfigure.metrics;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.boot.data.metrics.MetricsRepositoryMethodInvocationListener;
import org.springframework.data.repository.core.support.RepositoryFactoryBeanSupport;
import org.springframework.data.repository.core.support.RepositoryFactoryCustomizer;
import org.springframework.data.repository.core.support.RepositoryFactorySupport;
import org.springframework.util.Assert;
import org.springframework.util.function.SingletonSupplier;

/**
 * {@link BeanPostProcessor} to apply a {@link MetricsRepositoryMethodInvocationListener}
 * to all {@link RepositoryFactorySupport repository factories}.
 *
 * @author Phillip Webb
 */
class MetricsRepositoryMethodInvocationListenerBeanPostProcessor implements BeanPostProcessor {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: MetricsRepositoryMethodInvocationListenerBeanPostProcessor
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: BeanPostProcessor
	 *
	 * - 关联类型: BeansException, BeanPostProcessor,
	 * MetricsRepositoryMethodInvocationListener, RepositoryFactoryBeanSupport,
	 * RepositoryFactoryCustomizer, RepositoryFactorySupport, Assert, SingletonSupplier
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: MetricsRepositoryMethodInvocationListenerBeanPostProcessor - 继承: 无 -
	 * 实现/混入: BeanPostProcessor - 关联类型: BeansException, BeanPostProcessor,
	 * MetricsRepositoryMethodInvocationListener, RepositoryFactoryBeanSupport,
	 * RepositoryFactoryCustomizer, RepositoryFactorySupport, Assert, SingletonSupplier -
	 * 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final RepositoryFactoryCustomizer customizer;

	MetricsRepositoryMethodInvocationListenerBeanPostProcessor(
			SingletonSupplier<MetricsRepositoryMethodInvocationListener> listener) {
		this.customizer = new MetricsRepositoryFactoryCustomizer(listener);
	}

	@Override
	public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
		if (bean instanceof RepositoryFactoryBeanSupport) {
			((RepositoryFactoryBeanSupport<?, ?, ?>) bean).addRepositoryFactoryCustomizer(this.customizer);
		}
		return bean;
	}

	private static final class MetricsRepositoryFactoryCustomizer implements RepositoryFactoryCustomizer {

		private final SingletonSupplier<MetricsRepositoryMethodInvocationListener> listenerSupplier;

		private MetricsRepositoryFactoryCustomizer(
				SingletonSupplier<MetricsRepositoryMethodInvocationListener> listenerSupplier) {
			this.listenerSupplier = listenerSupplier;
		}

		@Override
		public void customize(RepositoryFactorySupport repositoryFactory) {
			MetricsRepositoryMethodInvocationListener listener = this.listenerSupplier.get();
			Assert.state(listener != null, "'listener' must not be null");
			repositoryFactory.addInvocationListener(listener);
		}

	}

}
