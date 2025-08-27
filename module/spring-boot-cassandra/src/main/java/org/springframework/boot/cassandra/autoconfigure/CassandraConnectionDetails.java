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

package org.springframework.boot.cassandra.autoconfigure;

import java.util.List;

import org.jspecify.annotations.Nullable;

import org.springframework.boot.autoconfigure.service.connection.ConnectionDetails;
import org.springframework.boot.ssl.SslBundle;

/**
 * Details required to establish a connection to a Cassandra service.
 *
 * @author Moritz Halbritter
 * @author Andy Wilkinson
 * @author Phillip Webb
 * @since 4.0.0
 */
public interface CassandraConnectionDetails extends ConnectionDetails {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: CassandraConnectionDetails
	 *
	 * - 继承: ConnectionDetails
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: ConnectionDetails, SslBundle
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: CassandraConnectionDetails - 继承: ConnectionDetails - 实现/混入: 无 -
	 * 关联类型: ConnectionDetails, SslBundle - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	/**
	 * Cluster node addresses.
	 * @return the cluster node addresses
	 */
	List<Node> getContactPoints();

	/**
	 * Login user of the server.
	 * @return the login user of the server or {@code null}
	 */
	default @Nullable String getUsername() {
		return null;
	}

	/**
	 * Login password of the server.
	 * @return the login password of the server or {@code null}
	 */
	default @Nullable String getPassword() {
		return null;
	}

	/**
	 * Datacenter that is considered "local". Contact points should be from this
	 * datacenter.
	 * @return the datacenter that is considered "local"
	 */
	@Nullable String getLocalDatacenter();

	/**
	 * SSL bundle to use.
	 * @return the SSL bundle to use
	 */
	default @Nullable SslBundle getSslBundle() {
		return null;
	}

	/**
	 * A Cassandra node.
	 *
	 * @param host the hostname
	 * @param port the port
	 */
	record Node(String host, int port) {
	}

}
