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

package org.springframework.boot.cache.metrics;

import io.micrometer.core.instrument.Tag;
import io.micrometer.core.instrument.binder.MeterBinder;
import io.micrometer.core.instrument.binder.cache.CaffeineCacheMetrics;

import org.springframework.cache.caffeine.CaffeineCache;

/**
 * {@link CacheMeterBinderProvider} implementation for Caffeine.
 *
 * @author Stephane Nicoll
 * @since 4.0.0
 */
public class CaffeineCacheMeterBinderProvider implements CacheMeterBinderProvider<CaffeineCache> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: CaffeineCacheMeterBinderProvider
	 *
	 * - 继承: 无
	 *
	 * - 实现/混入: CacheMeterBinderProvider<CaffeineCache>
	 *
	 * - 关联类型: Tag, MeterBinder, CaffeineCacheMetrics, CaffeineCache
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: CaffeineCacheMeterBinderProvider - 继承: 无 - 实现/混入:
	 * CacheMeterBinderProvider< CaffeineCache> - 关联类型: Tag, MeterBinder,
	 * CaffeineCacheMetrics, CaffeineCache - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/ 方法中组合使用导入类型。
	 */

	@Override
	public MeterBinder getMeterBinder(CaffeineCache cache, Iterable<Tag> tags) {
		return new CaffeineCacheMetrics<>(cache.getNativeCache(), cache.getName(), tags);
	}

}
