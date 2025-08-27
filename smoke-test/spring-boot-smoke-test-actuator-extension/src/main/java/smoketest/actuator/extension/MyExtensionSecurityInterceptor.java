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

package smoketest.actuator.extension;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.HandlerInterceptor;

class MyExtensionSecurityInterceptor implements HandlerInterceptor {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: MyExtensionSecurityInterceptor
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: HandlerInterceptor
	 *
	 * - 关联类型: HttpStatus, HandlerInterceptor
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: MyExtensionSecurityInterceptor - 继承: 无 - 实现/混入: HandlerInterceptor -
	 * 关联类型: HttpStatus, HandlerInterceptor - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		String auth = request.getHeader("Authorization");
		if (!"Bearer secret".equals(auth)) {
			response.sendError(HttpStatus.UNAUTHORIZED.value());
			return false;
		}
		return true;
	}

}
