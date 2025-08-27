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

package org.springframework.boot.restclient.observation;

import io.micrometer.observation.ObservationRegistry;

import org.springframework.boot.restclient.RestClientCustomizer;
import org.springframework.http.client.observation.ClientRequestObservationConvention;
import org.springframework.util.Assert;
import org.springframework.web.client.RestClient.Builder;

/**
 * {@link RestClientCustomizer} that configures the {@link Builder RestClient builder} to
 * record request observations.
 *
 * @author Moritz Halbritter
 * @since 4.0.0
 */
public class ObservationRestClientCustomizer implements RestClientCustomizer {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: ObservationRestClientCustomizer
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: RestClientCustomizer
	 *
	 * - 关联类型: ObservationRegistry, RestClientCustomizer,
	 * ClientRequestObservationConvention, Assert, Builder
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: ObservationRestClientCustomizer - 继承: 无 - 实现/混入:
	 * RestClientCustomizer - 关联类型: ObservationRegistry, RestClientCustomizer,
	 * ClientRequestObservationConvention, Assert, Builder - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final ObservationRegistry observationRegistry;

	private final ClientRequestObservationConvention observationConvention;

	/**
	 * Create a new {@link ObservationRestClientCustomizer}.
	 * @param observationRegistry the observation registry
	 * @param observationConvention the observation convention
	 */
	public ObservationRestClientCustomizer(ObservationRegistry observationRegistry,
			ClientRequestObservationConvention observationConvention) {
		Assert.notNull(observationConvention, "'observationConvention' must not be null");
		Assert.notNull(observationRegistry, "'observationRegistry' must not be null");
		this.observationRegistry = observationRegistry;
		this.observationConvention = observationConvention;
	}

	@Override
	public void customize(Builder restClientBuilder) {
		restClientBuilder.observationRegistry(this.observationRegistry);
		restClientBuilder.observationConvention(this.observationConvention);
	}

}
