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

package org.springframework.boot.jdbc.autoconfigure;

import org.springframework.beans.factory.BeanClassLoaderAware;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.jdbc.EmbeddedDatabaseConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabase;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;
import org.springframework.util.Assert;

/**
 * Configuration for embedded data sources.
 *
 * @author Phillip Webb
 * @author Stephane Nicoll
 * @since 4.0.0
 * @see DataSourceAutoConfiguration
 */
@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(DataSourceProperties.class)
public class EmbeddedDataSourceConfiguration implements BeanClassLoaderAware {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: EmbeddedDataSourceConfiguration
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: BeanClassLoaderAware
	 *
	 * - 关联类型: BeanClassLoaderAware, EnableConfigurationProperties,
	 * EmbeddedDatabaseConnection, Bean, Configuration, EmbeddedDatabase,
	 * EmbeddedDatabaseBuilder, EmbeddedDatabaseType
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: EmbeddedDataSourceConfiguration - 继承: 无 - 实现/混入:
	 * BeanClassLoaderAware - 关联类型: BeanClassLoaderAware, EnableConfigurationProperties,
	 * EmbeddedDatabaseConnection, Bean, Configuration, EmbeddedDatabase,
	 * EmbeddedDatabaseBuilder, EmbeddedDatabaseType - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	@SuppressWarnings("NullAway.Init")
	private ClassLoader classLoader;

	@Override
	public void setBeanClassLoader(ClassLoader classLoader) {
		this.classLoader = classLoader;
	}

	@Bean(destroyMethod = "shutdown")
	public EmbeddedDatabase dataSource(DataSourceProperties properties) {
		EmbeddedDatabaseType type = EmbeddedDatabaseConnection.get(this.classLoader).getType();
		String databaseName = properties.determineDatabaseName();
		Assert.state(type != null, "'type' must not be null");
		Assert.state(databaseName != null, "'databaseName' must not be null");
		return new EmbeddedDatabaseBuilder().setType(type).setName(databaseName).build();
	}

}
