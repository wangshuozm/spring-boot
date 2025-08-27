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

package org.springframework.boot.restclient;

import org.springframework.http.client.ClientHttpRequest;
import org.springframework.http.client.ClientHttpRequestInitializer;
import org.springframework.web.client.RestTemplate;

/**
 * Callback interface that can be used to customize the {@link ClientHttpRequest} sent
 * from a {@link RestTemplate}.
 *
 * @param <T> the {@link ClientHttpRequest} type
 * @author Ilya Lukyanovich
 * @author Phillip Webb
 * @since 4.0.0
 * @see RestTemplateBuilder
 * @see ClientHttpRequestInitializer
 */
@FunctionalInterface
public interface RestTemplateRequestCustomizer<T extends ClientHttpRequest> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: RestTemplateRequestCustomizer
	 *
	 * - 继承: ClientHttpRequest>
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: ClientHttpRequest, ClientHttpRequestInitializer, RestTemplate
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释- 类关系 - 类名: RestTemplateRequestCustomizer - 继承: ClientHttpRequest> - 实现/混入: 无 -
	 * 关联类型: ClientHttpRequest, ClientHttpRequestInitializer, RestTemplate - 说明: 该类通过继承/
	 * 实现与相关类型建立关系 ，且在成员/ 方法中组合使用导入类型。
	 */

	/**
	 * Customize the specified {@link ClientHttpRequest}.
	 * @param request the request to customize
	 */
	void customize(T request);

}
