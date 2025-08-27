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

package smoketest.test;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Simple component that just prints a message. Used to show how different types of
 * integration tests work.
 *
 * @author Phillip Webb
 */
@Component
public class WelcomeCommandLineRunner implements CommandLineRunner {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: WelcomeCommandLineRunner
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: CommandLineRunner
	 *
	 * - 关联类型: CommandLineRunner, Component
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: WelcomeCommandLineRunner - 继承: 无 - 实现/混入: CommandLineRunner - 关联类型:
	 * CommandLineRunner, Component - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	@Override
	public void run(String... args) throws Exception {
		System.out.println("***** WELCOME TO THE DEMO *****");
	}

}
