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

package org.springframework.boot.hazelcast.health;

import com.hazelcast.core.HazelcastInstance;

import org.springframework.boot.health.contributor.AbstractHealthIndicator;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.util.Assert;

/**
 * {@link HealthIndicator} for Hazelcast.
 *
 * @author Dmytro Nosan
 * @author Stephane Nicoll
 * @author Tommy Karlsson
 * @since 4.0.0
 */
public class HazelcastHealthIndicator extends AbstractHealthIndicator {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: HazelcastHealthIndicator
	 *
	 * - 继承: AbstractHealthIndicator
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: AbstractHealthIndicator, Health, HealthIndicator, Assert
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: HazelcastHealthIndicator - 继承: AbstractHealthIndicator - 实现/混入: 无 -
	 * 关联类型: AbstractHealthIndicator, Health, HealthIndicator, Assert - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final HazelcastInstance hazelcast;

	public HazelcastHealthIndicator(HazelcastInstance hazelcast) {
		super("Hazelcast health check failed");
		Assert.notNull(hazelcast, "'hazelcast' must not be null");
		this.hazelcast = hazelcast;
	}

	@Override
	protected void doHealthCheck(Health.Builder builder) {
		if (!this.hazelcast.getLifecycleService().isRunning()) {
			builder.down();
			return;
		}
		this.hazelcast.executeTransaction((context) -> {
			String uuid = this.hazelcast.getLocalEndpoint().getUuid().toString();
			builder.up().withDetail("name", this.hazelcast.getName()).withDetail("uuid", uuid);
			return null;
		});
	}

}
