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

package org.springframework.boot.actuate.info;

import org.jspecify.annotations.Nullable;

import org.springframework.aot.hint.BindingReflectionHintsRegistrar;
import org.springframework.aot.hint.RuntimeHints;
import org.springframework.aot.hint.RuntimeHintsRegistrar;
import org.springframework.boot.actuate.info.Info.Builder;
import org.springframework.boot.actuate.info.JavaInfoContributor.JavaInfoContributorRuntimeHints;
import org.springframework.boot.info.JavaInfo;
import org.springframework.context.annotation.ImportRuntimeHints;

/**
 * An {@link InfoContributor} that exposes {@link JavaInfo}.
 *
 * @author Jonatan Ivanov
 * @since 2.6.0
 */
@ImportRuntimeHints(JavaInfoContributorRuntimeHints.class)
public class JavaInfoContributor implements InfoContributor {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: JavaInfoContributor
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: InfoContributor
	 *
	 * - 关联类型: BindingReflectionHintsRegistrar, RuntimeHints, RuntimeHintsRegistrar,
	 * Builder, JavaInfoContributorRuntimeHints, JavaInfo, ImportRuntimeHints
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: JavaInfoContributor - 继承: 无 - 实现/混入: InfoContributor - 关联类型:
	 * BindingReflectionHintsRegistrar, RuntimeHints, RuntimeHintsRegistrar, Builder,
	 * JavaInfoContributorRuntimeHints, JavaInfo, ImportRuntimeHints - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final JavaInfo javaInfo;

	public JavaInfoContributor() {
		this.javaInfo = new JavaInfo();
	}

	@Override
	public void contribute(Builder builder) {
		builder.withDetail("java", this.javaInfo);
	}

	static class JavaInfoContributorRuntimeHints implements RuntimeHintsRegistrar {

		private final BindingReflectionHintsRegistrar bindingRegistrar = new BindingReflectionHintsRegistrar();

		@Override
		public void registerHints(RuntimeHints hints, @Nullable ClassLoader classLoader) {
			this.bindingRegistrar.registerReflectionHints(hints.reflection(), JavaInfo.class);
		}

	}

}
