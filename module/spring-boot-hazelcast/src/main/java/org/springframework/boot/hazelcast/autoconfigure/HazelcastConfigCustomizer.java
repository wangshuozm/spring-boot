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

package org.springframework.boot.hazelcast.autoconfigure;

import com.hazelcast.config.Config;

/**
 * Callback interface that can be implemented by beans wishing to customize the Hazelcast
 * server {@link Config configuration}.
 *
 * @author Jaromir Hamala
 * @author Stephane Nicoll
 * @since 4.0.0
 */
@FunctionalInterface
public interface HazelcastConfigCustomizer {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: HazelcastConfigCustomizer
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: 无
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: HazelcastConfigCustomizer - 继承: 无 - 实现/混入: 无 - 关联类型: 无 - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	/**
	 * Customize the configuration.
	 * @param config the {@link Config} to customize
	 */
	void customize(Config config);

}
