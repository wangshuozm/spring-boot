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

package smoketest.profile;

import smoketest.profile.service.MessageService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.ConfigurableEnvironment;

@SpringBootApplication
public class SampleProfileApplication implements CommandLineRunner {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: SampleProfileApplication
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: CommandLineRunner
	 *
	 * - 关联类型: Autowired, CommandLineRunner, SpringApplication, WebApplicationType,
	 * SpringBootApplication, ConfigurableEnvironment
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: SampleProfileApplication - 继承: 无 - 实现/混入: CommandLineRunner - 关联类型:
	 * Autowired, CommandLineRunner, SpringApplication, WebApplicationType,
	 * SpringBootApplication, ConfigurableEnvironment - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	// Simple example shows how a command line spring application can execute an
	// injected bean service. Also demonstrates how you can use @Value to inject
	// command line args ('--test.name=whatever') or application properties

	@Autowired
	private MessageService helloWorldService;

	@Override
	public void run(String... args) {
		System.out.println(this.helloWorldService.getMessage());
	}

	public static void main(String... args) {
		SpringApplication application = new SpringApplication(SampleProfileApplication.class) {

			@Override
			protected void bindToSpringApplication(ConfigurableEnvironment environment) {
			}

		};
		application.setWebApplicationType(WebApplicationType.NONE);
		application.run(args);
	}

}
