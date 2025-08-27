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

package org.springframework.boot.actuate.health;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.boot.health.contributor.ReactiveHealthIndicator;
import org.springframework.boot.health.contributor.Status;

/**
 * Description of health obtained from a {@link HealthIndicator} or
 * {@link ReactiveHealthIndicator}.
 *
 * @author Phillip Webb
 * @since 4.0.0
 */
public final class IndicatedHealthDescriptor extends HealthDescriptor {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: IndicatedHealthDescriptor
	 *
	 * - 继承: HealthDescriptor
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: JsonInclude, Include, Health, HealthIndicator, ReactiveHealthIndicator,
	 * Status
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: IndicatedHealthDescriptor - 继承: HealthDescriptor - 实现/混入: 无 - 关联类型:
	 * JsonInclude, Include, Health, HealthIndicator, ReactiveHealthIndicator, Status -
	 * 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	static final IndicatedHealthDescriptor UP = new IndicatedHealthDescriptor(Health.up().build());

	private final Health health;

	IndicatedHealthDescriptor(Health health) {
		this.health = health;
	}

	@Override
	public Status getStatus() {
		return this.health.getStatus();
	}

	@JsonInclude(Include.NON_EMPTY)
	public Map<String, Object> getDetails() {
		return this.health.getDetails();
	}

}
