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

package org.springframework.boot.restclient.autoconfigure;

import java.util.Collections;
import java.util.List;

import org.jspecify.annotations.Nullable;

import org.springframework.boot.http.client.ClientHttpRequestFactoryBuilder;
import org.springframework.boot.http.client.ClientHttpRequestFactorySettings;
import org.springframework.boot.restclient.RestClientCustomizer;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClient.Builder;

/**
 * Configure {@link Builder RestClient.Builder} with sensible defaults.
 * <p>
 * Can be injected into application code and used to define a custom
 * {@code RestClient.Builder} whose configuration is based upon that produced by
 * auto-configuration.
 *
 * @author Moritz Halbritter
 * @since 4.0.0
 */
public class RestClientBuilderConfigurer {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: RestClientBuilderConfigurer
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: ClientHttpRequestFactoryBuilder, ClientHttpRequestFactorySettings,
	 * RestClientCustomizer, RestClient, Builder
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: RestClientBuilderConfigurer - 继承: 无 - 实现/混入: 无 - 关联类型:
	 * ClientHttpRequestFactoryBuilder, ClientHttpRequestFactorySettings,
	 * RestClientCustomizer, RestClient, Builder - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final ClientHttpRequestFactoryBuilder<?> requestFactoryBuilder;

	private final ClientHttpRequestFactorySettings requestFactorySettings;

	private final List<RestClientCustomizer> customizers;

	private final @Nullable PropertiesRestClientCustomizer propertiesCustomizer;

	public RestClientBuilderConfigurer() {
		this(ClientHttpRequestFactoryBuilder.detect(), ClientHttpRequestFactorySettings.defaults(), null,
				Collections.emptyList());
	}

	RestClientBuilderConfigurer(ClientHttpRequestFactoryBuilder<?> requestFactoryBuilder,
			ClientHttpRequestFactorySettings requestFactorySettings,
			@Nullable PropertiesRestClientCustomizer propertiesCustomizer, List<RestClientCustomizer> customizers) {
		this.requestFactoryBuilder = requestFactoryBuilder;
		this.requestFactorySettings = requestFactorySettings;
		this.propertiesCustomizer = propertiesCustomizer;
		this.customizers = customizers;
	}

	/**
	 * Configure the specified {@link Builder RestClient.Builder}. The builder can be
	 * further tuned and default settings can be overridden.
	 * @param builder the {@link Builder RestClient.Builder} instance to configure
	 * @return the configured builder
	 */
	public RestClient.Builder configure(RestClient.Builder builder) {
		builder.requestFactory(this.requestFactoryBuilder.build(this.requestFactorySettings));
		applyCustomizers(builder);
		return builder;
	}

	private void applyCustomizers(RestClient.Builder builder) {
		if (this.propertiesCustomizer != null) {
			this.propertiesCustomizer.customize(builder);
		}
		for (RestClientCustomizer customizer : this.customizers) {
			customizer.customize(builder);
		}
	}

}
