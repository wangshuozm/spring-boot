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

package org.springframework.boot.webclient.autoconfigure;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.jspecify.annotations.Nullable;

import org.springframework.boot.context.properties.NestedConfigurationProperty;
import org.springframework.boot.http.client.autoconfigure.ApiversionProperties;
import org.springframework.boot.http.client.autoconfigure.reactive.AbstractClientHttpConnectorProperties;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * {@link AbstractClientHttpConnectorProperties} for properties to configure technologies
 * built on {@link WebClient}.
 *
 * @author Olga Maciaszek-Sharma
 * @author Rossen Stoyanchev
 * @author Phillip Webb
 * @since 4.0.0
 */
public abstract class AbstractWebClientProperties extends AbstractClientHttpConnectorProperties {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: AbstractWebClientProperties
	 *
	 * - 继承: AbstractClientHttpConnectorProperties
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: NestedConfigurationProperty, ApiversionProperties,
	 * AbstractClientHttpConnectorProperties, WebClient
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: AbstractWebClientProperties - 继承:
	 * AbstractClientHttpConnectorProperties - 实现/混入: 无 - 关联类型:
	 * NestedConfigurationProperty, ApiversionProperties,
	 * AbstractClientHttpConnectorProperties, WebClient - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	/**
	 * Base url to set in the underlying HTTP client group. By default, set to
	 * {@code null}.
	 */
	private @Nullable String baseUrl;

	/**
	 * Default request headers for interface client group. By default, set to empty
	 * {@link Map}.
	 */
	private Map<String, List<String>> defaultHeader = new LinkedHashMap<>();

	/**
	 * API version properties.
	 */
	@NestedConfigurationProperty
	private final ApiversionProperties apiversion = new ApiversionProperties();

	public @Nullable String getBaseUrl() {
		return this.baseUrl;
	}

	public void setBaseUrl(@Nullable String baseUrl) {
		this.baseUrl = baseUrl;
	}

	public Map<String, List<String>> getDefaultHeader() {
		return this.defaultHeader;
	}

	public void setDefaultHeader(Map<String, List<String>> defaultHeaders) {
		this.defaultHeader = defaultHeaders;
	}

	public ApiversionProperties getApiversion() {
		return this.apiversion;
	}

}
