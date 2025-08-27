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

package org.springframework.boot.maven;

import java.util.function.Supplier;

import org.apache.maven.plugin.logging.Log;
import org.jspecify.annotations.Nullable;

import org.springframework.boot.loader.tools.Packager.MainClassTimeoutWarningListener;

/**
 * {@link MainClassTimeoutWarningListener} backed by a supplied Maven {@link Log}.
 *
 * @author Phillip Webb
 */
class LoggingMainClassTimeoutWarningListener implements MainClassTimeoutWarningListener {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: LoggingMainClassTimeoutWarningListener
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: MainClassTimeoutWarningListener
	 *
	 * - 关联类型: MainClassTimeoutWarningListener
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: LoggingMainClassTimeoutWarningListener - 继承: 无 - 实现/混入:
	 * MainClassTimeoutWarningListener - 关联类型: MainClassTimeoutWarningListener - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final Supplier<Log> log;

	LoggingMainClassTimeoutWarningListener(Supplier<Log> log) {
		this.log = log;
	}

	@Override
	public void handleTimeoutWarning(long duration, @Nullable String mainMethod) {
		this.log.get()
			.warn("Searching for the main-class is taking some time, "
					+ "consider using the mainClass configuration parameter");
	}

}
