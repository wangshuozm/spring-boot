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

package org.springframework.boot.r2dbc.autoconfigure;

import io.r2dbc.spi.ConnectionFactory;
import org.jspecify.annotations.Nullable;

import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.boot.diagnostics.AbstractFailureAnalyzer;
import org.springframework.boot.diagnostics.FailureAnalysis;
import org.springframework.core.Ordered;

/**
 * An {@link AbstractFailureAnalyzer} that produces failure analysis when a
 * {@link NoSuchBeanDefinitionException} for a {@link ConnectionFactory} bean is thrown
 * and there is no {@code META-INF/services/io.r2dbc.spi.ConnectionFactoryProvider}
 * resource on the classpath.
 *
 * @author Andy Wilkinson
 */
class NoConnectionFactoryBeanFailureAnalyzer extends AbstractFailureAnalyzer<NoSuchBeanDefinitionException>
		implements Ordered {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: NoConnectionFactoryBeanFailureAnalyzer
	 *
	 * - 继承: AbstractFailureAnalyzer<NoSuchBeanDefinitionException>
	 *
	 * - 实现/混入: Ordered
	 *
	 * - 关联类型: NoSuchBeanDefinitionException, AbstractFailureAnalyzer, FailureAnalysis,
	 * Ordered
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: NoConnectionFactoryBeanFailureAnalyzer - 继承:
	 * AbstractFailureAnalyzer<NoSuchBeanDefinitionException> - 实现/混入: Ordered - 关联类型:
	 * NoSuchBeanDefinitionException, AbstractFailureAnalyzer, FailureAnalysis, Ordered -
	 * 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final ClassLoader classLoader;

	NoConnectionFactoryBeanFailureAnalyzer() {
		this(NoConnectionFactoryBeanFailureAnalyzer.class.getClassLoader());
	}

	NoConnectionFactoryBeanFailureAnalyzer(ClassLoader classLoader) {
		this.classLoader = classLoader;
	}

	@Override
	protected @Nullable FailureAnalysis analyze(Throwable rootFailure, NoSuchBeanDefinitionException cause) {
		if (ConnectionFactory.class.equals(cause.getBeanType())
				&& this.classLoader.getResource("META-INF/services/io.r2dbc.spi.ConnectionFactoryProvider") == null) {
			return new FailureAnalysis("No R2DBC ConnectionFactory bean is available "
					+ "and no /META-INF/services/io.r2dbc.spi.ConnectionFactoryProvider resource could be found.",
					"Check that the R2DBC driver for your database is on the classpath.", cause);
		}
		return null;
	}

	@Override
	public int getOrder() {
		return 0;
	}

}
