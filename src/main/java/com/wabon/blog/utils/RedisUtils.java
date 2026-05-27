package com.wabon.blog.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * @author 220419
 * @description
 * @date 2026/5/25
 */
@Component
public class RedisUtils {
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 设置缓存（带过期时间）
     * @param key
     * @param value
     * @param timeout
     * @param timeUnit
     */
    public void set(String key, Object value, long timeout, TimeUnit timeUnit) {
        redisTemplate.opsForValue().set(key, value, timeout, timeUnit);
    }

    /**
     * 获取缓存
     * @param key
     * @return
     */
    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }

    /**
     * 删除缓存
     * @param key
     */
    public void delete(String key) {
        redisTemplate.delete(key);
    }

    /**
     * 判断是否存在
     * @param key
     * @return
     */
    public boolean hasKey(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }

    /**
     * 获取所有匹配的key
     * @param pattern
     * @return
     */
    public Set<String> getKeys(String pattern) {
        return redisTemplate.keys(pattern);
    }

    /**
     * 计数器 +1（返回增加后的值）
     * @param key
     * @return
     */
    public Long increment(String key) {
        return redisTemplate.opsForValue().increment(key);
    }

    /**
     * 设置过期时间
     * @param key
     * @param timeout
     * @param unit
     * @return
     */
    public boolean expire(String key, long timeout, TimeUnit unit) {
        return redisTemplate.equals(redisTemplate.expire(key, timeout, unit));
    }
    // ========== ZSet（有序集合）==========

    /**
     * 添加元素到 ZSet（指定分数）
     * @param key 集合 key
     * @param value 元素值
     * @param score 分数
     */
    public void zAdd(String key, Object value, double score) {
        redisTemplate.opsForZSet().add(key, value, score);
    }
    /**
     * 增加元素的分数
     * @param key 集合 key
     * @param value 元素值
     * @param delta 增加的分值
     * @return 增加后的分数
     */
    public Double zIncrementScore(String key, Object value, double delta) {
        return redisTemplate.opsForZSet().incrementScore(key, value, delta);
    }
    /**
     * 获取元素的分数
     * @param key 集合 key
     * @param value 元素值
     * @return 分数
     */
    public Double zScore(String key, Object value) {
        return redisTemplate.opsForZSet().score(key, value);
    }
    /**
     * 获取 ZSet 的元素数量
     * @param key 集合 key
     * @return 元素数量
     */
    public Long zSize(String key) {
        return redisTemplate.opsForZSet().size(key);
    }
    /**
     * 获取元素在 ZSet 中的排名（从小到大，分数低的排名靠前）
     * @param key 集合 key
     * @param value 元素值
     * @return 排名（从 0 开始）
     */
    public Long zRank(String key, Object value) {
        return redisTemplate.opsForZSet().rank(key, value);
    }
    /**
     * 获取元素在 ZSet 中的排名（从大到小，分数高的排名靠前）
     * @param key 集合 key
     * @param value 元素值
     * @return 排名（从 0 开始）
     */
    public Long zReverseRank(String key, Object value) {
        return redisTemplate.opsForZSet().reverseRank(key, value);
    }
    /**
     * 获取 ZSet 中指定范围的元素（从小到大，分数低的在前）
     * @param key 集合 key
     * @param start 开始索引（从 0 开始）
     * @param end 结束索引（-1 表示到最后）
     * @return 元素集合
     */
    public Set<Object> zRange(String key, long start, long end) {
        return redisTemplate.opsForZSet().range(key, start, end);
    }
    /**
     * 获取 ZSet 中指定范围的元素（从大到小，分数高的在前）
     * @param key 集合 key
     * @param start 开始索引（从 0 开始）
     * @param end 结束索引（-1 表示到最后）
     * @return 元素集合
     */
    public Set<Object> zReverseRange(String key, long start, long end) {
        return redisTemplate.opsForZSet().reverseRange(key, start, end);
    }
    /**
     * 获取 ZSet 中指定分数范围的元素（从小到大）
     * @param key 集合 key
     * @param min 最小分数
     * @param max 最大分数
     * @return 元素集合
     */
    public Set<Object> zRangeByScore(String key, double min, double max) {
        return redisTemplate.opsForZSet().rangeByScore(key, min, max);
    }
    /**
     * 获取 ZSet 中指定分数范围的元素（从大到小）
     * @param key 集合 key
     * @param min 最小分数
     * @param max 最大分数
     * @return 元素集合
     */
    public Set<Object> zReverseRangeByScore(String key, double min, double max) {
        return redisTemplate.opsForZSet().reverseRangeByScore(key, min, max);
    }
    /**
     * 删除 ZSet 中的元素
     * @param key 集合 key
     * @param values 要删除的元素
     * @return 删除的数量
     */
    public Long zRemove(String key, Object... values) {
        return redisTemplate.opsForZSet().remove(key, values);
    }
    /**
     * 删除 ZSet 中指定排名范围的元素
     * @param key 集合 key
     * @param start 开始排名
     * @param end 结束排名
     * @return 删除的数量
     */
    public Long zRemoveRange(String key, long start, long end) {
        return redisTemplate.opsForZSet().removeRange(key, start, end);
    }
    // ========== Hash ==========
    /**
     * 设置 Hash 字段
     */
    public void hSet(String key, String field, Object value) {
        redisTemplate.opsForHash().put(key, field, value);
    }
    /**
     * 获取 Hash 字段
     */
    public Object hGet(String key, String field) {
        return redisTemplate.opsForHash().get(key, field);
    }

    /**
     * 获取 Hash 所有字段
     */
    public Map<Object, Object> hGetAll(String key) {
        return redisTemplate.opsForHash().entries(key);
    }

    /**
     * Hash 字段自增
     */
    public Long hIncrement(String key, String field, long delta) {
        return redisTemplate.opsForHash().increment(key, field, delta);
    }
}
