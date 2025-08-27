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

package org.springframework.boot.data.cassandra.autoconfigure;

import java.lang.annotation.Annotation;

import org.springframework.boot.autoconfigure.data.AbstractRepositoryConfigurationSourceSupport;
import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.data.cassandra.repository.config.EnableReactiveCassandraRepositories;
import org.springframework.data.cassandra.repository.config.ReactiveCassandraRepositoryConfigurationExtension;
import org.springframework.data.repository.config.RepositoryConfigurationExtension;

/**
 * {@link ImportBeanDefinitionRegistrar} used to auto-configure Spring Data Cassandra
 * Reactive Repositories.
 *
 * @author Eddú Meléndez
 */
class CassandraReactiveRepositoriesRegistrar extends AbstractRepositoryConfigurationSourceSupport {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: CassandraReactiveRepositoriesRegistrar
	 *
	 * - 继承: AbstractRepositoryConfigurationSourceSupport
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: AbstractRepositoryConfigurationSourceSupport,
	 * ImportBeanDefinitionRegistrar, EnableReactiveCassandraRepositories,
	 * ReactiveCassandraRepositoryConfigurationExtension, RepositoryConfigurationExtension
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: CassandraReactiveRepositoriesRegistrar - 继承:
	 * AbstractRepositoryConfigurationSourceSupport - 实现/混入: 无 - 关联类型:
	 * AbstractRepositoryConfigurationSourceSupport, ImportBeanDefinitionRegistrar,
	 * EnableReactiveCassandraRepositories,
	 * ReactiveCassandraRepositoryConfigurationExtension, RepositoryConfigurationExtension
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/ 方法中组合使用导入类型。
	 */

	@Override
	protected Class<? extends Annotation> getAnnotation() {
		return EnableReactiveCassandraRepositories.class;
	}

	@Override
	protected Class<?> getConfiguration() {
		return EnableReactiveCassandraRepositoriesConfiguration.class;
	}

	@Override
	protected RepositoryConfigurationExtension getRepositoryConfigurationExtension() {
		return new ReactiveCassandraRepositoryConfigurationExtension();
	}

	@EnableReactiveCassandraRepositories
	private static final class EnableReactiveCassandraRepositoriesConfiguration {

	}

}
