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

package org.springframework.boot.tomcat.autoconfigure.servlet;

import org.springframework.boot.tomcat.ConfigurableTomcatWebServerFactory;
import org.springframework.boot.tomcat.autoconfigure.TomcatServerProperties;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.core.Ordered;
import org.springframework.util.ObjectUtils;

/**
 * {@link WebServerFactoryCustomizer} to apply {@link TomcatServerProperties} to Tomcat
 * web servers.
 *
 * @author Brian Clozel
 * @author Phillip Webb
 */
class TomcatServletWebServerFactoryCustomizer
		implements WebServerFactoryCustomizer<TomcatServletWebServerFactory>, Ordered {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: TomcatServletWebServerFactoryCustomizer
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: WebServerFactoryCustomizer<TomcatServletWebServerFactory>, Ordered
	 *
	 * - 关联类型: ConfigurableTomcatWebServerFactory, TomcatServerProperties,
	 * TomcatServletWebServerFactory, WebServerFactoryCustomizer, Ordered, ObjectUtils
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: TomcatServletWebServerFactoryCustomizer - 继承: 无 - 实现/混入:
	 * WebServerFactoryCustomizer<TomcatServletWebServerFactory>, Ordered - 关联类型:
	 * ConfigurableTomcatWebServerFactory, TomcatServerProperties,
	 * TomcatServletWebServerFactory, WebServerFactoryCustomizer, Ordered, ObjectUtils -
	 * 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final TomcatServerProperties tomcatProperties;

	TomcatServletWebServerFactoryCustomizer(TomcatServerProperties tomcatProperties) {
		this.tomcatProperties = tomcatProperties;
	}

	@Override
	public int getOrder() {
		return 0;
	}

	@Override
	public void customize(TomcatServletWebServerFactory factory) {
		if (!ObjectUtils.isEmpty(this.tomcatProperties.getAdditionalTldSkipPatterns())) {
			factory.getTldSkipPatterns().addAll(this.tomcatProperties.getAdditionalTldSkipPatterns());
		}
		if (this.tomcatProperties.getRedirectContextRoot() != null) {
			customizeRedirectContextRoot(factory, this.tomcatProperties.getRedirectContextRoot());
		}
		customizeUseRelativeRedirects(factory, this.tomcatProperties.isUseRelativeRedirects());
	}

	private void customizeRedirectContextRoot(ConfigurableTomcatWebServerFactory factory, boolean redirectContextRoot) {
		factory.addContextCustomizers((context) -> context.setMapperContextRootRedirectEnabled(redirectContextRoot));
	}

	private void customizeUseRelativeRedirects(ConfigurableTomcatWebServerFactory factory,
			boolean useRelativeRedirects) {
		factory.addContextCustomizers((context) -> context.setUseRelativeRedirects(useRelativeRedirects));
	}

}
