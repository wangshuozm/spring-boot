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

package org.springframework.boot.micrometer.metrics.autoconfigure.export.newrelic;

import io.micrometer.newrelic.ClientProviderType;
import io.micrometer.newrelic.NewRelicConfig;
import org.jspecify.annotations.Nullable;

import org.springframework.boot.micrometer.metrics.autoconfigure.export.properties.StepRegistryPropertiesConfigAdapter;

/**
 * Adapter to convert {@link NewRelicProperties} to a {@link NewRelicConfig}.
 *
 * @author Jon Schneider
 * @author Neil Powell
 * @since 4.0.0
 */
public class NewRelicPropertiesConfigAdapter extends StepRegistryPropertiesConfigAdapter<NewRelicProperties>
		implements NewRelicConfig {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: NewRelicPropertiesConfigAdapter
	 *
	 * - 继承: StepRegistryPropertiesConfigAdapter<NewRelicProperties>
	 *
	 * - 实现/混入: NewRelicConfig
	 *
	 * - 关联类型: ClientProviderType, NewRelicConfig, StepRegistryPropertiesConfigAdapter
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: NewRelicPropertiesConfigAdapter - 继承:
	 * StepRegistryPropertiesConfigAdapter<NewRelicProperties> - 实现/混入: NewRelicConfig -
	 * 关联类型: ClientProviderType, NewRelicConfig, StepRegistryPropertiesConfigAdapter - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	public NewRelicPropertiesConfigAdapter(NewRelicProperties properties) {
		super(properties);
	}

	@Override
	public String prefix() {
		return "management.newrelic.metrics.export";
	}

	@Override
	public boolean meterNameEventTypeEnabled() {
		return getRequired(NewRelicProperties::isMeterNameEventTypeEnabled,
				NewRelicConfig.super::meterNameEventTypeEnabled);
	}

	@Override
	public String eventType() {
		return getRequired(NewRelicProperties::getEventType, NewRelicConfig.super::eventType);
	}

	@Override
	public ClientProviderType clientProviderType() {
		return getRequired(NewRelicProperties::getClientProviderType, NewRelicConfig.super::clientProviderType);
	}

	@Override
	@SuppressWarnings("NullAway") // Lambda isn't detected with the correct nullability
	public @Nullable String apiKey() {
		return get(NewRelicProperties::getApiKey, NewRelicConfig.super::apiKey);
	}

	@Override
	@SuppressWarnings("NullAway") // Lambda isn't detected with the correct nullability
	public @Nullable String accountId() {
		return get(NewRelicProperties::getAccountId, NewRelicConfig.super::accountId);
	}

	@Override
	public String uri() {
		return getRequired(NewRelicProperties::getUri, NewRelicConfig.super::uri);
	}

}
