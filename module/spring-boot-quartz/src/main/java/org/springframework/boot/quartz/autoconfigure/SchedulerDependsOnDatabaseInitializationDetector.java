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

package org.springframework.boot.quartz.autoconfigure;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import org.quartz.Scheduler;

import org.springframework.boot.sql.init.dependency.AbstractBeansOfTypeDependsOnDatabaseInitializationDetector;
import org.springframework.boot.sql.init.dependency.DependsOnDatabaseInitializationDetector;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;

/**
 * A {@link DependsOnDatabaseInitializationDetector} for Quartz {@link Scheduler} and
 * {@link SchedulerFactoryBean}.
 *
 * @author Andy Wilkinson
 */
class SchedulerDependsOnDatabaseInitializationDetector
		extends AbstractBeansOfTypeDependsOnDatabaseInitializationDetector {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: SchedulerDependsOnDatabaseInitializationDetector
	 *
	 * - 继承: AbstractBeansOfTypeDependsOnDatabaseInitializationDetector
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: AbstractBeansOfTypeDependsOnDatabaseInitializationDetector,
	 * DependsOnDatabaseInitializationDetector, SchedulerFactoryBean
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: SchedulerDependsOnDatabaseInitializationDetector - 继承:
	 * AbstractBeansOfTypeDependsOnDatabaseInitializationDetector - 实现/混入: 无 - 关联类型:
	 * AbstractBeansOfTypeDependsOnDatabaseInitializationDetector,
	 * DependsOnDatabaseInitializationDetector, SchedulerFactoryBean - 说明: 该类通过继承/
	 * 实现与相关类型建立关系， 且在成员/ 方法中组合使用导入类型。
	 */

	@Override
	protected Set<Class<?>> getDependsOnDatabaseInitializationBeanTypes() {
		return new HashSet<>(Arrays.asList(Scheduler.class, SchedulerFactoryBean.class));
	}

}
