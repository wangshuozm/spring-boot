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

package org.springframework.boot.buildpack.platform.docker;

import org.jspecify.annotations.Nullable;

/**
 * A {@link ProgressUpdateEvent} fired for image events.
 *
 * @author Phillip Webb
 * @author Scott Frederick
 * @since 2.4.0
 */
public class ImageProgressUpdateEvent extends ProgressUpdateEvent {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: ImageProgressUpdateEvent
	 *
	 * - 继承: ProgressUpdateEvent
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: 无
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: ImageProgressUpdateEvent - 继承: ProgressUpdateEvent - 实现/混入: 无 -
	 * 关联类型: 无 - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final @Nullable String id;

	protected ImageProgressUpdateEvent(@Nullable String id, String status, @Nullable ProgressDetail progressDetail,
			@Nullable String progress) {
		super(status, progressDetail, progress);
		this.id = id;
	}

	/**
	 * Returns the ID of the image layer being updated if available.
	 * @return the ID of the updated layer or {@code null}
	 */
	public @Nullable String getId() {
		return this.id;
	}

}
