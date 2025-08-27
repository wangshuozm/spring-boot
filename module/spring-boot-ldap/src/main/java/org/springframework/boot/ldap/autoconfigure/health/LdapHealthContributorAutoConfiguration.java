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

package org.springframework.boot.ldap.autoconfigure.health;

import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.health.autoconfigure.contributor.CompositeHealthContributorConfiguration;
import org.springframework.boot.health.autoconfigure.contributor.ConditionalOnEnabledHealthIndicator;
import org.springframework.boot.health.contributor.HealthContributor;
import org.springframework.boot.ldap.autoconfigure.LdapAutoConfiguration;
import org.springframework.boot.ldap.health.LdapHealthIndicator;
import org.springframework.context.annotation.Bean;
import org.springframework.ldap.core.LdapOperations;

/**
 * {@link EnableAutoConfiguration Auto-configuration} for {@link LdapHealthIndicator}.
 *
 * @author Eddú Meléndez
 * @author Stephane Nicoll
 * @since 4.0.0
 */
@AutoConfiguration(after = LdapAutoConfiguration.class)
@ConditionalOnClass({ LdapOperations.class, LdapHealthIndicator.class, ConditionalOnEnabledHealthIndicator.class })
@ConditionalOnBean(LdapOperations.class)
@ConditionalOnEnabledHealthIndicator("ldap")
public final class LdapHealthContributorAutoConfiguration
		extends CompositeHealthContributorConfiguration<LdapHealthIndicator, LdapOperations> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: LdapHealthContributorAutoConfiguration
	 *
	 * - 继承: CompositeHealthContributorConfiguration<LdapHealthIndicator
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: ConfigurableListableBeanFactory, AutoConfiguration,
	 * EnableAutoConfiguration, ConditionalOnBean, ConditionalOnClass,
	 * ConditionalOnMissingBean, CompositeHealthContributorConfiguration,
	 * ConditionalOnEnabledHealthIndicator
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释 - 类关系 - 类名: LdapHealthContributorAutoConfiguration - 继承:
	 * CompositeHealthContributorConfiguration < LdapHealthIndicator - 实现 / 混入: 无 - 关联类型:
	 * ConfigurableListableBeanFactory, AutoConfiguration, EnableAutoConfiguration,
	 * ConditionalOnBean, ConditionalOnClass, ConditionalOnMissingBean,
	 * CompositeHealthContributorConfiguration, ConditionalOnEnabledHealthIndicator - 说明:
	 * 该类通过继承 / 实现与相关类型建立关系 ， 且在成员 / 方法中组合使用导入类型。
	 */

	LdapHealthContributorAutoConfiguration() {
		super(LdapHealthIndicator::new);
	}

	@Bean
	@ConditionalOnMissingBean(name = { "ldapHealthIndicator", "ldapHealthContributor" })
	HealthContributor ldapHealthContributor(ConfigurableListableBeanFactory beanFactory) {
		return createContributor(beanFactory, LdapOperations.class);
	}

}
