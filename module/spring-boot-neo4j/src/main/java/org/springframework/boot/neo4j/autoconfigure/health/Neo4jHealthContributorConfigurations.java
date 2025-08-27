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

package org.springframework.boot.neo4j.autoconfigure.health;

import org.neo4j.driver.Driver;
import reactor.core.publisher.Flux;

import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.health.autoconfigure.contributor.CompositeHealthContributorConfiguration;
import org.springframework.boot.health.autoconfigure.contributor.CompositeReactiveHealthContributorConfiguration;
import org.springframework.boot.health.contributor.HealthContributor;
import org.springframework.boot.health.contributor.ReactiveHealthContributor;
import org.springframework.boot.neo4j.health.Neo4jHealthIndicator;
import org.springframework.boot.neo4j.health.Neo4jReactiveHealthIndicator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Health contributor options for Neo4j.
 *
 * @author Michael J. Simons
 * @author Stephane Nicoll
 */
class Neo4jHealthContributorConfigurations {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: Neo4jHealthContributorConfigurations
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: Flux, ConfigurableListableBeanFactory, ConditionalOnClass,
	 * ConditionalOnMissingBean, CompositeHealthContributorConfiguration,
	 * CompositeReactiveHealthContributorConfiguration, HealthContributor,
	 * ReactiveHealthContributor
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: Neo4jHealthContributorConfigurations - 继承: 无 - 实现/混入: 无 - 关联类型:
	 * Flux, ConfigurableListableBeanFactory, ConditionalOnClass,
	 * ConditionalOnMissingBean, CompositeHealthContributorConfiguration,
	 * CompositeReactiveHealthContributorConfiguration, HealthContributor,
	 * ReactiveHealthContributor - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	@Configuration(proxyBeanMethods = false)
	@ConditionalOnClass(Neo4jHealthIndicator.class)
	static class Neo4jConfiguration extends CompositeHealthContributorConfiguration<Neo4jHealthIndicator, Driver> {

		Neo4jConfiguration() {
			super(Neo4jHealthIndicator::new);
		}

		@Bean
		@ConditionalOnMissingBean(name = { "neo4jHealthIndicator", "neo4jHealthContributor" })
		HealthContributor neo4jHealthContributor(ConfigurableListableBeanFactory beanFactory) {
			return createContributor(beanFactory, Driver.class);
		}

	}

	@Configuration(proxyBeanMethods = false)
	@ConditionalOnClass({ Flux.class, Neo4jReactiveHealthIndicator.class })
	static class Neo4jReactiveConfiguration
			extends CompositeReactiveHealthContributorConfiguration<Neo4jReactiveHealthIndicator, Driver> {

		Neo4jReactiveConfiguration() {
			super(Neo4jReactiveHealthIndicator::new);
		}

		@Bean
		@ConditionalOnMissingBean(name = { "neo4jHealthIndicator", "neo4jHealthContributor" })
		ReactiveHealthContributor neo4jHealthContributor(ConfigurableListableBeanFactory beanFactory) {
			return createContributor(beanFactory, Driver.class);
		}

	}

}
