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

package org.springframework.boot.ldap.autoconfigure;

import org.jspecify.annotations.Nullable;

import org.springframework.core.env.Environment;

/**
 * Adapts {@link LdapProperties} to {@link LdapConnectionDetails}.
 *
 * @author Philipp Kessler
 */
class PropertiesLdapConnectionDetails implements LdapConnectionDetails {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: PropertiesLdapConnectionDetails
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: LdapConnectionDetails
	 *
	 * - 关联类型: Environment
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: PropertiesLdapConnectionDetails - 继承: 无 - 实现/混入:
	 * LdapConnectionDetails - 关联类型: Environment - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final LdapProperties properties;

	private final Environment environment;

	PropertiesLdapConnectionDetails(LdapProperties properties, Environment environment) {
		this.properties = properties;
		this.environment = environment;
	}

	@Override
	public String[] getUrls() {
		return this.properties.determineUrls(this.environment);
	}

	@Override
	public @Nullable String getBase() {
		return this.properties.getBase();
	}

	@Override
	public @Nullable String getUsername() {
		return this.properties.getUsername();
	}

	@Override
	public @Nullable String getPassword() {
		return this.properties.getPassword();
	}

}
