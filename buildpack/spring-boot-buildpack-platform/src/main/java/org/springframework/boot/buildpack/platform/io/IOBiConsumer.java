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

package org.springframework.boot.buildpack.platform.io;

import java.io.IOException;

/**
 * BiConsumer that can safely throw {@link IOException IO exceptions}.
 *
 * @param <T> the first consumed type
 * @param <U> the second consumed type
 * @author Phillip Webb
 * @since 2.3.0
 */
@FunctionalInterface
public interface IOBiConsumer<T, U> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: IOBiConsumer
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
	 * 中文注释-类关系 - 类名: IOBiConsumer - 继承: 无 - 实现/混入: 无 - 关联类型: 无 - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	/**
	 * Performs this operation on the given argument.
	 * @param t the first instance to consume
	 * @param u the second instance to consumer
	 * @throws IOException on IO error
	 */
	void accept(T t, U u) throws IOException;

}
