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

package org.springframework.boot.data.jpa.autoconfigure;

import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.data.envers.repository.support.EnversRevisionRepositoryFactoryBean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * {@link ImportBeanDefinitionRegistrar} used to auto-configure Spring Data Envers
 * Repositories.
 *
 * @author Stefano Cordio
 */
class EnversRevisionRepositoriesRegistrar extends JpaRepositoriesRegistrar {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: EnversRevisionRepositoriesRegistrar
	 *
	 * - 继承: JpaRepositoriesRegistrar
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: ImportBeanDefinitionRegistrar, EnversRevisionRepositoryFactoryBean,
	 * EnableJpaRepositories
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: EnversRevisionRepositoriesRegistrar - 继承: JpaRepositoriesRegistrar -
	 * 实现/混入: 无 - 关联类型: ImportBeanDefinitionRegistrar,
	 * EnversRevisionRepositoryFactoryBean, EnableJpaRepositories - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	@Override
	protected Class<?> getConfiguration() {
		return EnableJpaRepositoriesConfiguration.class;
	}

	@EnableJpaRepositories(repositoryFactoryBeanClass = EnversRevisionRepositoryFactoryBean.class)
	private static final class EnableJpaRepositoriesConfiguration {

	}

}
