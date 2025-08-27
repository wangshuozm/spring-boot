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

package org.springframework.boot.actuate.web.exchanges;

import java.util.List;

import org.springframework.boot.actuate.endpoint.OperationResponseBody;
import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.util.Assert;

/**
 * {@link Endpoint @Endpoint} to expose {@link HttpExchange} information.
 *
 * @author Dave Syer
 * @author Andy Wilkinson
 * @since 3.0.0
 */
@Endpoint(id = "httpexchanges")
public class HttpExchangesEndpoint {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: HttpExchangesEndpoint
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: OperationResponseBody, Endpoint, ReadOperation, Assert
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: HttpExchangesEndpoint - 继承: 无 - 实现/混入: 无 - 关联类型:
	 * OperationResponseBody, Endpoint, ReadOperation, Assert - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final HttpExchangeRepository repository;

	/**
	 * Create a new {@link HttpExchangesEndpoint} instance.
	 * @param repository the exchange repository
	 */
	public HttpExchangesEndpoint(HttpExchangeRepository repository) {
		Assert.notNull(repository, "'repository' must not be null");
		this.repository = repository;
	}

	@ReadOperation
	public HttpExchangesDescriptor httpExchanges() {
		return new HttpExchangesDescriptor(this.repository.findAll());
	}

	/**
	 * Description of an application's {@link HttpExchange} entries.
	 */
	public static final class HttpExchangesDescriptor implements OperationResponseBody {

		private final List<HttpExchange> exchanges;

		private HttpExchangesDescriptor(List<HttpExchange> exchanges) {
			this.exchanges = exchanges;
		}

		public List<HttpExchange> getExchanges() {
			return this.exchanges;
		}

	}

}
