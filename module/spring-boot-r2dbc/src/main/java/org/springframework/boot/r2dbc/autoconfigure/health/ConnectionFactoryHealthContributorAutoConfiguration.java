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

package org.springframework.boot.r2dbc.autoconfigure.health;

import io.r2dbc.spi.ConnectionFactory;

import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.health.autoconfigure.contributor.CompositeReactiveHealthContributorConfiguration;
import org.springframework.boot.health.autoconfigure.contributor.ConditionalOnEnabledHealthIndicator;
import org.springframework.boot.health.contributor.ReactiveHealthContributor;
import org.springframework.boot.r2dbc.autoconfigure.R2dbcAutoConfiguration;
import org.springframework.boot.r2dbc.health.ConnectionFactoryHealthIndicator;
import org.springframework.context.annotation.Bean;

/**
 * {@link EnableAutoConfiguration Auto-configuration} for
 * {@link ConnectionFactoryHealthIndicator}.
 *
 * @author Mark Paluch
 * @since 4.0.0
 */
@AutoConfiguration(after = R2dbcAutoConfiguration.class)
@ConditionalOnClass({ ConnectionFactory.class, ConditionalOnEnabledHealthIndicator.class })
@ConditionalOnBean(ConnectionFactory.class)
@ConditionalOnEnabledHealthIndicator("r2dbc")
public final class ConnectionFactoryHealthContributorAutoConfiguration
		extends CompositeReactiveHealthContributorConfiguration<ConnectionFactoryHealthIndicator, ConnectionFactory> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: ConnectionFactoryHealthContributorAutoConfiguration
	 *
	 * - 继承:
	 * CompositeReactiveHealthContributorConfiguration<ConnectionFactoryHealthIndicator
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: ConfigurableListableBeanFactory, AutoConfiguration,
	 * EnableAutoConfiguration, ConditionalOnBean, ConditionalOnClass,
	 * ConditionalOnMissingBean, CompositeReactiveHealthContributorConfiguration,
	 * ConditionalOnEnabledHealthIndicator
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释 - 类关系 - 类名: ConnectionFactoryHealthContributorAutoConfiguration - 继承:
	 * CompositeReactiveHealthContributorConfiguration < ConnectionFactoryHealthIndicator
	 * - 实现 / 混入: 无 - 关联类型: ConfigurableListableBeanFactory, AutoConfiguration,
	 * EnableAutoConfiguration, ConditionalOnBean, ConditionalOnClass,
	 * ConditionalOnMissingBean, CompositeReactiveHealthContributorConfiguration,
	 * ConditionalOnEnabledHealthIndicator - 说明: 该类通过继承 / 实现与相关类型建立关系 ， 且在成员 /
	 * 方法中组合使用导入类型。
	 */

	ConnectionFactoryHealthContributorAutoConfiguration() {
		super(ConnectionFactoryHealthIndicator::new);
	}

	@Bean
	@ConditionalOnMissingBean(name = { "r2dbcHealthIndicator", "r2dbcHealthContributor" })
	ReactiveHealthContributor r2dbcHealthContributor(ConfigurableListableBeanFactory beanFactory) {
		return createContributor(beanFactory, ConnectionFactory.class);
	}

}
