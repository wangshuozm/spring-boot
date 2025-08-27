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

import org.springframework.boot.docker.compose.service.connection.DockerComposeConnectionDetailsFactory;
import org.springframework.boot.r2dbc.autoconfigure.R2dbcConnectionDetails;

/**
 * {@link DockerComposeConnectionDetailsFactory} to create {@link R2dbcConnectionDetails}
 * for an {@link OracleContainer#FREE} service.
 *
 * @author Andy Wilkinson
 */
class OracleFreeR2dbcDockerComposeConnectionDetailsFactory extends OracleR2dbcDockerComposeConnectionDetailsFactory {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: OracleFreeR2dbcDockerComposeConnectionDetailsFactory
	 *
	 * - 继承: OracleR2dbcDockerComposeConnectionDetailsFactory
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: DockerComposeConnectionDetailsFactory, R2dbcConnectionDetails
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: OracleFreeR2dbcDockerComposeConnectionDetailsFactory - 继承:
	 * OracleR2dbcDockerComposeConnectionDetailsFactory - 实现/混入: 无 - 关联类型:
	 * DockerComposeConnectionDetailsFactory, R2dbcConnectionDetails - 说明:
	 * 该类通过继承/实现与相关类型建立关系， 且在成员/方法中组合使用导入类型。
	 */

	protected OracleFreeR2dbcDockerComposeConnectionDetailsFactory() {
		super(OracleContainer.FREE);
	}

}
