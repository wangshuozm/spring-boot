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

package org.springframework.boot.data.redis.health;

import java.util.Properties;

import org.springframework.boot.health.contributor.Health;
import org.springframework.data.redis.connection.ClusterInfo;

/**
 * Shared class used by {@link RedisHealthIndicator} and
 * {@link RedisReactiveHealthIndicator} to provide health details.
 *
 * @author Phillip Webb
 */
final class RedisHealth {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: RedisHealth
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: Health, ClusterInfo
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: RedisHealth - 继承: 无 - 实现/混入: 无 - 关联类型: Health, ClusterInfo - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private RedisHealth() {
	}

	static Health.Builder up(Health.Builder builder, Properties info) {
		builder.withDetail("version", info.getProperty("redis_version"));
		return builder.up();
	}

	static Health.Builder fromClusterInfo(Health.Builder builder, ClusterInfo clusterInfo) {
		Long clusterSize = clusterInfo.getClusterSize();
		if (clusterSize != null) {
			builder.withDetail("cluster_size", clusterSize);
		}
		Long slotsOk = clusterInfo.getSlotsOk();
		if (slotsOk != null) {
			builder.withDetail("slots_up", slotsOk);
		}
		Long slotsFail = clusterInfo.getSlotsFail();
		if (slotsFail != null) {
			builder.withDetail("slots_fail", slotsFail);
		}
		if ("fail".equalsIgnoreCase(clusterInfo.getState())) {
			return builder.down();
		}
		else {
			return builder.up();
		}
	}

}
