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

/**
 * A repository for {@link HttpExchange} instances.
 *
 * @author Dave Syer
 * @author Andy Wilkinson
 * @since 3.0.0
 */
public interface HttpExchangeRepository {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: HttpExchangeRepository
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: 无
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: HttpExchangeRepository - 继承: 无 - 实现/混入: 无 - 关联类型: 无 - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	/**
	 * Find all {@link HttpExchange} instances contained in the repository.
	 * @return all contained HTTP exchanges
	 */
	List<HttpExchange> findAll();

	/**
	 * Adds an {@link HttpExchange} instance to the repository.
	 * @param httpExchange the HTTP exchange to add
	 */
	void add(HttpExchange httpExchange);

}
