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

package org.springframework.boot.tomcat.autoconfigure;

import org.apache.tomcat.websocket.server.WsSci;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnNotWarDeployment;
import org.springframework.boot.autoconfigure.condition.ConditionalOnThreading;
import org.springframework.boot.thread.Threading;
import org.springframework.boot.tomcat.autoconfigure.reactive.TomcatReactiveWebServerAutoConfiguration;
import org.springframework.boot.tomcat.autoconfigure.servlet.TomcatServletWebServerAutoConfiguration;
import org.springframework.boot.web.server.autoconfigure.ServerProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

/**
 * {@link Configuration Configuration} for a Tomcat-based reactive or servlet web server.
 *
 * @author Andy Wilkinson
 * @since 4.0.0
 * @see TomcatReactiveWebServerAutoConfiguration
 * @see TomcatServletWebServerAutoConfiguration
 */
@ConditionalOnNotWarDeployment
@Configuration(proxyBeanMethods = false)
public class TomcatWebServerConfiguration {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: TomcatWebServerConfiguration
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: ConditionalOnClass, ConditionalOnNotWarDeployment, ConditionalOnThreading,
	 * Threading, TomcatReactiveWebServerAutoConfiguration,
	 * TomcatServletWebServerAutoConfiguration, ServerProperties, Bean
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: TomcatWebServerConfiguration - 继承: 无 - 实现/混入: 无 - 关联类型:
	 * ConditionalOnClass, ConditionalOnNotWarDeployment, ConditionalOnThreading,
	 * Threading, TomcatReactiveWebServerAutoConfiguration,
	 * TomcatServletWebServerAutoConfiguration, ServerProperties, Bean - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	@Bean
	TomcatWebServerFactoryCustomizer tomcatWebServerFactoryCustomizer(Environment environment,
			ServerProperties serverProperties, TomcatServerProperties tomcatProperties) {
		return new TomcatWebServerFactoryCustomizer(environment, serverProperties, tomcatProperties);
	}

	@Bean
	@ConditionalOnThreading(Threading.VIRTUAL)
	TomcatVirtualThreadsWebServerFactoryCustomizer tomcatVirtualThreadsProtocolHandlerCustomizer() {
		return new TomcatVirtualThreadsWebServerFactoryCustomizer();
	}

	@Configuration(proxyBeanMethods = false)
	@ConditionalOnClass(WsSci.class)
	static class TomcatWebSocketConfiguration {

		@Bean
		WebSocketTomcatWebServerFactoryCustomizer webSocketWebServerCustomizer() {
			return new WebSocketTomcatWebServerFactoryCustomizer();
		}

	}

}
