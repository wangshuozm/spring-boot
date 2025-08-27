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

package org.springframework.boot.jdbc;

import java.util.Set;

import org.springframework.boot.sql.init.dependency.AbstractBeansOfTypeDependsOnDatabaseInitializationDetector;
import org.springframework.boot.sql.init.dependency.DependsOnDatabaseInitializationDetector;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcOperations;
import org.springframework.jdbc.core.simple.JdbcClient;

/**
 * {@link DependsOnDatabaseInitializationDetector} for Spring Framework's JDBC support.
 *
 * @author Andy Wilkinson
 */
class SpringJdbcDependsOnDatabaseInitializationDetector
		extends AbstractBeansOfTypeDependsOnDatabaseInitializationDetector {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: SpringJdbcDependsOnDatabaseInitializationDetector
	 *
	 * - 继承: AbstractBeansOfTypeDependsOnDatabaseInitializationDetector
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: AbstractBeansOfTypeDependsOnDatabaseInitializationDetector,
	 * DependsOnDatabaseInitializationDetector, JdbcOperations,
	 * NamedParameterJdbcOperations, JdbcClient
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: SpringJdbcDependsOnDatabaseInitializationDetector - 继承:
	 * AbstractBeansOfTypeDependsOnDatabaseInitializationDetector - 实现/混入: 无 - 关联类型:
	 * AbstractBeansOfTypeDependsOnDatabaseInitializationDetector,
	 * DependsOnDatabaseInitializationDetector, JdbcOperations,
	 * NamedParameterJdbcOperations, JdbcClient - 说明: 该类通过继承/ 实现与相关类型建立关系， 且在成员/
	 * 方法中组合使用导入类型。
	 */

	@Override
	protected Set<Class<?>> getDependsOnDatabaseInitializationBeanTypes() {
		return Set.of(JdbcClient.class, JdbcOperations.class, NamedParameterJdbcOperations.class);
	}

}
