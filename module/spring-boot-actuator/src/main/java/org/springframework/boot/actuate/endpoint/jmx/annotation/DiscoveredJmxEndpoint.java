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

package org.springframework.boot.actuate.endpoint.jmx.annotation;

import java.util.Collection;

import org.springframework.boot.actuate.endpoint.Access;
import org.springframework.boot.actuate.endpoint.EndpointId;
import org.springframework.boot.actuate.endpoint.annotation.AbstractDiscoveredEndpoint;
import org.springframework.boot.actuate.endpoint.annotation.EndpointDiscoverer;
import org.springframework.boot.actuate.endpoint.jmx.ExposableJmxEndpoint;
import org.springframework.boot.actuate.endpoint.jmx.JmxOperation;

/**
 * A discovered {@link ExposableJmxEndpoint JMX endpoint}.
 *
 * @author Phillip Webb
 */
class DiscoveredJmxEndpoint extends AbstractDiscoveredEndpoint<JmxOperation> implements ExposableJmxEndpoint {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: DiscoveredJmxEndpoint
	 *
	 * - 继承: AbstractDiscoveredEndpoint<JmxOperation>
	 *
	 * - 实现/混入: ExposableJmxEndpoint
	 *
	 * - 关联类型: Access, EndpointId, AbstractDiscoveredEndpoint, EndpointDiscoverer,
	 * ExposableJmxEndpoint, JmxOperation
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: DiscoveredJmxEndpoint - 继承: AbstractDiscoveredEndpoint<JmxOperation>
	 * - 实现/混入: ExposableJmxEndpoint - 关联类型: Access, EndpointId,
	 * AbstractDiscoveredEndpoint, EndpointDiscoverer, ExposableJmxEndpoint, JmxOperation
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	@SuppressWarnings("removal")
	DiscoveredJmxEndpoint(EndpointDiscoverer<?, ?> discoverer, Object endpointBean, EndpointId id, Access defaultAccess,
			Collection<JmxOperation> operations) {
		super(discoverer, endpointBean, id, defaultAccess, operations);
	}

}
