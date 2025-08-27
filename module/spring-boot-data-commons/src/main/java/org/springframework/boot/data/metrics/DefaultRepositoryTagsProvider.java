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

package org.springframework.boot.data.metrics;

import java.lang.reflect.Method;
import java.util.function.Function;

import io.micrometer.core.instrument.Tag;
import io.micrometer.core.instrument.Tags;
import org.jspecify.annotations.Nullable;

import org.springframework.data.repository.core.support.RepositoryMethodInvocationListener.RepositoryMethodInvocation;
import org.springframework.data.repository.core.support.RepositoryMethodInvocationListener.RepositoryMethodInvocationResult;
import org.springframework.data.repository.core.support.RepositoryMethodInvocationListener.RepositoryMethodInvocationResult.State;
import org.springframework.util.StringUtils;

/**
 * Default {@link RepositoryTagsProvider} implementation.
 *
 * @author Phillip Webb
 * @since 4.0.0
 */
public class DefaultRepositoryTagsProvider implements RepositoryTagsProvider {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: DefaultRepositoryTagsProvider
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: RepositoryTagsProvider
	 *
	 * - 关联类型: Tag, Tags, RepositoryMethodInvocation, RepositoryMethodInvocationResult,
	 * State, StringUtils
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: DefaultRepositoryTagsProvider - 继承: 无 - 实现/混入:
	 * RepositoryTagsProvider - 关联类型: Tag, Tags, RepositoryMethodInvocation,
	 * RepositoryMethodInvocationResult, State, StringUtils - 说明:
	 * 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private static final Tag EXCEPTION_NONE = Tag.of("exception", "None");

	@Override
	public Iterable<Tag> repositoryTags(RepositoryMethodInvocation invocation) {
		Tags tags = Tags.empty();
		tags = and(tags, invocation.getRepositoryInterface(), "repository", this::getSimpleClassName);
		tags = and(tags, invocation.getMethod(), "method", Method::getName);
		RepositoryMethodInvocationResult result = invocation.getResult();
		if (result != null) {
			tags = and(tags, result.getState(), "state", State::name);
			tags = and(tags, result.getError(), "exception", this::getExceptionName, EXCEPTION_NONE);
		}
		return tags;
	}

	private <T> Tags and(Tags tags, @Nullable T instance, String key, Function<T, String> value) {
		return and(tags, instance, key, value, null);
	}

	private <T> Tags and(Tags tags, @Nullable T instance, String key, Function<T, String> value,
			@Nullable Tag fallback) {
		if (instance != null) {
			return tags.and(key, value.apply(instance));
		}
		return (fallback != null) ? tags.and(fallback) : tags;
	}

	private String getExceptionName(Throwable error) {
		return getSimpleClassName(error.getClass());
	}

	private String getSimpleClassName(Class<?> type) {
		String simpleName = type.getSimpleName();
		return (!StringUtils.hasText(simpleName)) ? type.getName() : simpleName;
	}

}
