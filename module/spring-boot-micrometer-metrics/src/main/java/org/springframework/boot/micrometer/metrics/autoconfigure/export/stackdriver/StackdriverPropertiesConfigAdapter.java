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

package org.springframework.boot.micrometer.metrics.autoconfigure.export.stackdriver;

import java.util.Map;

import io.micrometer.stackdriver.StackdriverConfig;

import org.springframework.boot.micrometer.metrics.autoconfigure.export.properties.StepRegistryPropertiesConfigAdapter;

/**
 * Adapter to convert {@link StackdriverProperties} to a {@link StackdriverConfig}.
 *
 * @author Johannes Graf
 * @since 4.0.0
 */
public class StackdriverPropertiesConfigAdapter extends StepRegistryPropertiesConfigAdapter<StackdriverProperties>
		implements StackdriverConfig {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: StackdriverPropertiesConfigAdapter
	 *
	 * - 继承: StepRegistryPropertiesConfigAdapter<StackdriverProperties>
	 *
	 * - 实现/混入: StackdriverConfig
	 *
	 * - 关联类型: StackdriverConfig, StepRegistryPropertiesConfigAdapter
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: StackdriverPropertiesConfigAdapter - 继承:
	 * StepRegistryPropertiesConfigAdapter<StackdriverProperties> - 实现/混入:
	 * StackdriverConfig - 关联类型: StackdriverConfig, StepRegistryPropertiesConfigAdapter -
	 * 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	public StackdriverPropertiesConfigAdapter(StackdriverProperties properties) {
		super(properties);
	}

	@Override
	public String prefix() {
		return "management.stackdriver.metrics.export";
	}

	@Override
	public String projectId() {
		return getRequired(StackdriverProperties::getProjectId, StackdriverConfig.super::projectId);
	}

	@Override
	public String resourceType() {
		return getRequired(StackdriverProperties::getResourceType, StackdriverConfig.super::resourceType);
	}

	@Override
	public Map<String, String> resourceLabels() {
		return getRequired(StackdriverProperties::getResourceLabels, StackdriverConfig.super::resourceLabels);
	}

	@Override
	public boolean useSemanticMetricTypes() {
		return getRequired(StackdriverProperties::isUseSemanticMetricTypes,
				StackdriverConfig.super::useSemanticMetricTypes);
	}

	@Override
	public String metricTypePrefix() {
		return getRequired(StackdriverProperties::getMetricTypePrefix, StackdriverConfig.super::metricTypePrefix);
	}

	@Override
	public boolean autoCreateMetricDescriptors() {
		return getRequired(StackdriverProperties::isAutoCreateMetricDescriptors,
				StackdriverConfig.super::autoCreateMetricDescriptors);
	}

}
