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

package org.springframework.boot.cloudfoundry.actuate.autoconfigure.endpoint;

import java.util.Set;

import org.jspecify.annotations.Nullable;

import org.springframework.boot.actuate.autoconfigure.endpoint.condition.EndpointExposureOutcomeContributor;
import org.springframework.boot.actuate.autoconfigure.endpoint.expose.EndpointExposure;
import org.springframework.boot.actuate.autoconfigure.endpoint.expose.IncludeExcludeEndpointFilter;
import org.springframework.boot.actuate.endpoint.EndpointId;
import org.springframework.boot.actuate.endpoint.ExposableEndpoint;
import org.springframework.boot.autoconfigure.condition.ConditionMessage.Builder;
import org.springframework.boot.autoconfigure.condition.ConditionOutcome;
import org.springframework.boot.cloud.CloudPlatform;
import org.springframework.core.env.Environment;

/**
 * {@link EndpointExposureOutcomeContributor} to expose {@link EndpointExposure#WEB web}
 * endpoints for Cloud Foundry.
 *
 * @author Phillip Webb
 */
class CloudFoundryEndpointExposureOutcomeContributor implements EndpointExposureOutcomeContributor {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: CloudFoundryEndpointExposureOutcomeContributor
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: EndpointExposureOutcomeContributor
	 *
	 * - 关联类型: EndpointExposureOutcomeContributor, EndpointExposure,
	 * IncludeExcludeEndpointFilter, EndpointId, ExposableEndpoint, Builder,
	 * ConditionOutcome, CloudPlatform
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: CloudFoundryEndpointExposureOutcomeContributor - 继承: 无 - 实现/混入:
	 * EndpointExposureOutcomeContributor - 关联类型: EndpointExposureOutcomeContributor,
	 * EndpointExposure, IncludeExcludeEndpointFilter, EndpointId, ExposableEndpoint,
	 * Builder, ConditionOutcome, CloudPlatform - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private static final String PROPERTY = "management.endpoints.cloud-foundry.exposure";

	private final @Nullable IncludeExcludeEndpointFilter<?> filter;

	CloudFoundryEndpointExposureOutcomeContributor(Environment environment) {
		this.filter = (!CloudPlatform.CLOUD_FOUNDRY.isActive(environment)) ? null
				: new IncludeExcludeEndpointFilter<>(ExposableEndpoint.class, environment, PROPERTY, "*");
	}

	@Override
	public @Nullable ConditionOutcome getExposureOutcome(EndpointId endpointId, Set<EndpointExposure> exposures,
			Builder message) {
		if (exposures.contains(EndpointExposure.WEB) && this.filter != null && this.filter.match(endpointId)) {
			return ConditionOutcome.match(message.because("marked as exposed by a '" + PROPERTY + "' property"));
		}
		return null;
	}

}
