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

package org.springframework.boot.docs.web.servlet.springmvc.messageconverters;

import java.io.IOException;

import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.converter.AbstractHttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;

class AdditionalHttpMessageConverter extends AbstractHttpMessageConverter<Object> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: AdditionalHttpMessageConverter
	 *
	 * - 继承: AbstractHttpMessageConverter<Object>
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: HttpInputMessage, HttpOutputMessage, AbstractHttpMessageConverter,
	 * HttpMessageNotReadableException, HttpMessageNotWritableException
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: AdditionalHttpMessageConverter - 继承:
	 * AbstractHttpMessageConverter<Object> - 实现/混入: 无 - 关联类型: HttpInputMessage,
	 * HttpOutputMessage, AbstractHttpMessageConverter, HttpMessageNotReadableException,
	 * HttpMessageNotWritableException - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	@Override
	protected boolean supports(Class<?> type) {
		return false;
	}

	@Override
	protected Object readInternal(Class<?> type, HttpInputMessage inputMessage)
			throws IOException, HttpMessageNotReadableException {
		return null;
	}

	@Override
	protected void writeInternal(Object instance, HttpOutputMessage outputMessage)
			throws IOException, HttpMessageNotWritableException {
	}

}
