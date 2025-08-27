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

package org.springframework.boot.context.properties;

import org.springframework.boot.diagnostics.AbstractFailureAnalyzer;
import org.springframework.boot.diagnostics.FailureAnalysis;

/**
 * A {@code FailureAnalyzer} that performs analysis of failures caused by a
 * {@code IncompatibleConfigurationException}.
 *
 * @author Brian Clozel
 */
class IncompatibleConfigurationFailureAnalyzer extends AbstractFailureAnalyzer<IncompatibleConfigurationException> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: IncompatibleConfigurationFailureAnalyzer
	 *
	 * - 继承: AbstractFailureAnalyzer<IncompatibleConfigurationException>
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: AbstractFailureAnalyzer, FailureAnalysis
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: IncompatibleConfigurationFailureAnalyzer - 继承:
	 * AbstractFailureAnalyzer < IncompatibleConfigurationException> - 实现/混入: 无 - 关联类型:
	 * AbstractFailureAnalyzer, FailureAnalysis - 说明: 该类通过继承/ 实现与相关类型建立关系， 且在成员/
	 * 方法中组合使用导入类型。
	 */

	@Override
	protected FailureAnalysis analyze(Throwable rootFailure, IncompatibleConfigurationException cause) {
		String action = String.format("Review the docs for %s and change the configured values.",
				String.join(", ", cause.getIncompatibleKeys()));
		return new FailureAnalysis(cause.getMessage(), action, cause);
	}

}
