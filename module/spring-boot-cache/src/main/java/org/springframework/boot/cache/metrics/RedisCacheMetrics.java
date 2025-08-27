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

import java.util.concurrent.TimeUnit;

import io.micrometer.core.instrument.FunctionCounter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tag;
import io.micrometer.core.instrument.TimeGauge;
import io.micrometer.core.instrument.binder.cache.CacheMeterBinder;
import org.jspecify.annotations.Nullable;

import org.springframework.data.redis.cache.RedisCache;

/**
 * {@link CacheMeterBinder} for {@link RedisCache}.
 *
 * @author Stephane Nicoll
 * @since 4.0.0
 */
public class RedisCacheMetrics extends CacheMeterBinder<RedisCache> {

	/*
	 * 中文注释-类关系
	 *
	 * - 类名: RedisCacheMetrics
	 *
	 * - 继承: CacheMeterBinder<RedisCache>
	 *
	 * - 实现/混入: 无
	 *
	 * - 关联类型: FunctionCounter, MeterRegistry, Tag, TimeGauge, CacheMeterBinder,
	 * RedisCache
	 *
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 *
	 */

	/*
	 * 中文注释-类关系 - 类名: RedisCacheMetrics - 继承: CacheMeterBinder<RedisCache> - 实现/混入: 无 -
	 * 关联类型: FunctionCounter, MeterRegistry, Tag, TimeGauge, CacheMeterBinder, RedisCache
	 * - 说明: 该类通过继承/实现与相关类型建立关系，且在成员/方法中组合使用导入类型。
	 */

	private final RedisCache cache;

	public RedisCacheMetrics(RedisCache cache, Iterable<Tag> tags) {
		super(cache, cache.getName(), tags);
		this.cache = cache;
	}

	@Override
	protected @Nullable Long size() {
		return null;
	}

	@Override
	protected long hitCount() {
		return this.cache.getStatistics().getHits();
	}

	@Override
	protected Long missCount() {
		return this.cache.getStatistics().getMisses();
	}

	@Override
	protected @Nullable Long evictionCount() {
		return null;
	}

	@Override
	protected long putCount() {
		return this.cache.getStatistics().getPuts();
	}

	@Override
	protected void bindImplementationSpecificMetrics(MeterRegistry registry) {
		FunctionCounter.builder("cache.removals", this.cache, (cache) -> cache.getStatistics().getDeletes())
			.tags(getTagsWithCacheName())
			.description("Cache removals")
			.register(registry);
		FunctionCounter.builder("cache.gets", this.cache, (cache) -> cache.getStatistics().getPending())
			.tags(getTagsWithCacheName())
			.tag("result", "pending")
			.description("The number of pending requests")
			.register(registry);
		TimeGauge
			.builder("cache.lock.duration", this.cache, TimeUnit.NANOSECONDS,
					(cache) -> cache.getStatistics().getLockWaitDuration(TimeUnit.NANOSECONDS))
			.tags(getTagsWithCacheName())
			.description("The time the cache has spent waiting on a lock")
			.register(registry);
	}

}
