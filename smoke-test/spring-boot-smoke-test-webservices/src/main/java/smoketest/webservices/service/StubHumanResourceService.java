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

package smoketest.webservices.service;

import java.time.LocalDate;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import org.springframework.stereotype.Service;

@Service
class StubHumanResourceService implements HumanResourceService {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: StubHumanResourceService
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: HumanResourceService
	 *
	 * - 关联类型: Service
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: StubHumanResourceService - 继承: 无 - 实现/混入: HumanResourceService -
	 * 关联类型: Service - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private static final Log logger = LogFactory.getLog(StubHumanResourceService.class);

	@Override
	public void bookHoliday(LocalDate startDate, LocalDate endDate, String name) {
		logger.info("Booking holiday for [" + startDate + " - " + endDate + "] for [" + name + "]");
	}

}
