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

package smoketest.actuator;

import org.springframework.boot.actuate.endpoint.web.annotation.RestControllerEndpoint;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * The Sample rest controller endpoint with exception.
 *
 * @author Guirong Hu
 */
@Component
@RestControllerEndpoint(id = "exception")
@SuppressWarnings("removal")
public class SampleRestControllerEndpointWithException {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: SampleRestControllerEndpointWithException
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: RestControllerEndpoint, HttpStatus, ResponseEntity, Component,
	 * ExceptionHandler, GetMapping, RestControllerAdvice
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: SampleRestControllerEndpointWithException - 继承: 无 - 实现/混入: 无 - 关联类型:
	 * RestControllerEndpoint, HttpStatus, ResponseEntity, Component, ExceptionHandler,
	 * GetMapping, RestControllerAdvice - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/ 方法中组合使用导入类型。
	 */

	@GetMapping("/")
	public String exception() {
		throw new CustomException();
	}

	@RestControllerAdvice
	static class CustomExceptionHandler {

		@ExceptionHandler(CustomException.class)
		ResponseEntity<String> handleCustomException(CustomException e) {
			return new ResponseEntity<>("this is a custom exception body", HttpStatus.I_AM_A_TEAPOT);
		}

	}

	static class CustomException extends RuntimeException {

	}

}
