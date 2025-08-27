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

package smoketest.data.rest.service;

import java.io.Serializable;

import org.springframework.util.Assert;

public class CitySearchCriteria implements Serializable {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: CitySearchCriteria
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: Serializable
	 *
	 * - 关联类型: Assert
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: CitySearchCriteria - 继承: 无 - 实现/混入: Serializable - 关联类型: Assert -
	 * 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private static final long serialVersionUID = 1L;

	private final String name;

	public CitySearchCriteria(String name) {
		Assert.notNull(name, "'name' must not be null");
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

}
