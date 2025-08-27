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

package org.springframework.boot.loader.ref;

import java.lang.ref.Cleaner.Cleanable;

/**
 * Wrapper for {@link java.lang.ref.Cleaner} providing registration support.
 *
 * @author Phillip Webb
 * @since 3.2.0
 */
public interface Cleaner {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: Cleaner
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
	 * 中文注释-类关系 - 类名: Cleaner - 继承: 无 - 实现/混入: 无 - 关联类型: 无 - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	/**
	 * Provides access to the default clean instance which delegates to
	 * {@link java.lang.ref.Cleaner}.
	 */
	Cleaner instance = DefaultCleaner.instance;

	/**
	 * Registers an object and the clean action to run when the object becomes phantom
	 * reachable.
	 * @param obj the object to monitor
	 * @param action the cleanup action to run
	 * @return a {@link Cleanable} instance
	 * @see java.lang.ref.Cleaner#register(Object, Runnable)
	 */
	Cleanable register(Object obj, Runnable action);

}
