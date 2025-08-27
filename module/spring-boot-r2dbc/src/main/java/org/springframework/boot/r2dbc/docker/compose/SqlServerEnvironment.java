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

package org.springframework.boot.r2dbc.docker.compose;

import java.util.Map;

import org.jspecify.annotations.Nullable;

import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

/**
 * MS SQL Server environment details.
 *
 * @author Andy Wilkinson
 */
class SqlServerEnvironment {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: SqlServerEnvironment
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: Assert, StringUtils
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: SqlServerEnvironment - 继承: 无 - 实现/混入: 无 - 关联类型: Assert, StringUtils
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final String username = "SA";

	private final String password;

	SqlServerEnvironment(Map<String, @Nullable String> env) {
		this.password = extractPassword(env);
	}

	private String extractPassword(Map<String, @Nullable String> env) {
		String password = env.get("MSSQL_SA_PASSWORD");
		password = (password != null) ? password : env.get("SA_PASSWORD");
		Assert.state(StringUtils.hasLength(password), "No MSSQL password found");
		return password;
	}

	String getUsername() {
		return this.username;
	}

	String getPassword() {
		return this.password;
	}

}
