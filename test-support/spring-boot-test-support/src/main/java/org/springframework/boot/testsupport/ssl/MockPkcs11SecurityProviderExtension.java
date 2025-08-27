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

package org.springframework.boot.testsupport.ssl;

import java.security.Security;

import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.Extension;
import org.junit.jupiter.api.extension.ExtensionContext;

/**
 * {@link Extension} to support {@link MockPkcs11SecurityProvider}.
 *
 * @author Phillip Webb
 * @see MockPkcs11Security
 */
class MockPkcs11SecurityProviderExtension implements BeforeAllCallback, AfterAllCallback {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: MockPkcs11SecurityProviderExtension
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: BeforeAllCallback, AfterAllCallback
	 *
	 * - 关联类型: 无
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: MockPkcs11SecurityProviderExtension - 继承: 无 - 实现/混入:
	 * BeforeAllCallback, AfterAllCallback - 关联类型: 无 - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	@Override
	public void beforeAll(ExtensionContext context) throws Exception {
		Security.addProvider(MockPkcs11SecurityProvider.INSTANCE);
	}

	@Override
	public void afterAll(ExtensionContext context) throws Exception {
		Security.removeProvider(MockPkcs11SecurityProvider.NAME);
	}

}
