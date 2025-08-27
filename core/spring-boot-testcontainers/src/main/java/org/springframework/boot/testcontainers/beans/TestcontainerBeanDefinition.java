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

package org.springframework.boot.testcontainers.beans;

import org.jspecify.annotations.Nullable;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.core.annotation.MergedAnnotations;

/**
 * Extended {@link org.springframework.beans.factory.config.BeanDefinition} interface used
 * to register testcontainer beans.
 *
 * @author Phillip Webb
 * @since 3.1.0
 */
public interface TestcontainerBeanDefinition extends BeanDefinition {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: TestcontainerBeanDefinition
	 *
	 * - 继承: BeanDefinition
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: BeanDefinition, MergedAnnotations
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: TestcontainerBeanDefinition - 继承: BeanDefinition - 实现/混入: 无 - 关联类型:
	 * BeanDefinition, MergedAnnotations - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	/**
	 * Return the container image name or {@code null} if the image name is not yet known.
	 * @return the container image name
	 */
	@Nullable String getContainerImageName();

	/**
	 * Return any annotations declared alongside the container.
	 * @return annotations declared with the container
	 */
	MergedAnnotations getAnnotations();

}
