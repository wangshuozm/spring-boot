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

package org.springframework.boot.tomcat.autoconfigure.actuate.web.server;

import java.util.Collection;
import java.util.function.Function;

import org.apache.catalina.Valve;
import org.apache.catalina.valves.AccessLogValve;
import org.jspecify.annotations.Nullable;

import org.springframework.boot.actuate.autoconfigure.web.server.AccessLogCustomizer;
import org.springframework.boot.tomcat.ConfigurableTomcatWebServerFactory;

/**
 * {@link AccessLogCustomizer} for Tomcat.
 *
 * @param <T> the type of factory that can be customized
 * @author Andy Wilkinson
 */
class TomcatAccessLogCustomizer<T extends ConfigurableTomcatWebServerFactory> extends AccessLogCustomizer<T> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: TomcatAccessLogCustomizer
	 *
	 * - 继承: ConfigurableTomcatWebServerFactory>
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: AccessLogCustomizer, ConfigurableTomcatWebServerFactory
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: TomcatAccessLogCustomizer - 继承: ConfigurableTomcatWebServerFactory>
	 * - 实现/混入: 无 - 关联类型: AccessLogCustomizer, ConfigurableTomcatWebServerFactory - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final Function<T, Collection<Valve>> engineValvesExtractor;

	TomcatAccessLogCustomizer(TomcatManagementServerProperties properties,
			Function<T, Collection<Valve>> engineValvesExtractor) {
		super(properties.getAccesslog().getPrefix());
		this.engineValvesExtractor = engineValvesExtractor;
	}

	@Override
	public void customize(T factory) {
		AccessLogValve accessLogValve = findAccessLogValve(factory);
		if (accessLogValve == null) {
			return;
		}
		accessLogValve.setPrefix(customizePrefix(accessLogValve.getPrefix()));
	}

	private @Nullable AccessLogValve findAccessLogValve(T factory) {
		for (Valve engineValve : this.engineValvesExtractor.apply(factory)) {
			if (engineValve instanceof AccessLogValve accessLogValve) {
				return accessLogValve;
			}
		}
		return null;
	}

}
