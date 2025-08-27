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

package org.springframework.boot.testsupport.container;

import org.testcontainers.containers.GenericContainer;
import org.testcontainers.utility.DockerImageName;

/**
 * A {@link GenericContainer} for Hazelcast.
 *
 * @author Dmytro Nosan
 */
public final class HazelcastContainer extends GenericContainer<HazelcastContainer> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: HazelcastContainer
	 *
	 * - 继承: GenericContainer<HazelcastContainer>
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: 无
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: HazelcastContainer - 继承: GenericContainer<HazelcastContainer> -
	 * 实现/混入: 无 - 关联类型: 无 - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private static final int DEFAULT_PORT = 5701;

	public HazelcastContainer(DockerImageName dockerImageName) {
		super(dockerImageName);
		addExposedPorts(DEFAULT_PORT);
	}

	/**
	 * Sets the cluster name.
	 * @param clusterName the cluster name
	 * @return this instance
	 */
	public HazelcastContainer withClusterName(String clusterName) {
		return withEnv("HZ_CLUSTERNAME", clusterName);
	}

}
