package org.example.springaiagentdemo.lock;


import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.util.List;
import java.util.UUID;

@Component
public class RedisDistributedLock {

    private final StringRedisTemplate redisTemplate;

    public RedisDistributedLock(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    /**
     * 尝试获取分布式锁。
     *
     * @return 获取成功返回唯一 token，获取失败返回 null
     */
    public String tryLock(String lockKey, Duration leaseTime) {

        if (leaseTime == null || leaseTime.isZero() || leaseTime.isNegative()) {
            throw new IllegalArgumentException("leaseTime 必须大于 0");
        }

        // 每次请求生成唯一标识
        String token = UUID.randomUUID().toString();

        // SET NX + EX：原子性地设置锁和过期时间
        Boolean success = redisTemplate.opsForValue()
                .setIfAbsent(lockKey, token, leaseTime);

        return Boolean.TRUE.equals(success) ? token : null;
    }

    /**
     * 安全释放锁。
     *
     * 只有当前持有者才能删除锁。
     */
    public boolean unlock(String lockKey, String token) {

        String luaScript = """
                if redis.call('get', KEYS[1]) == ARGV[1] then
                    return redis.call('del', KEYS[1])
                else
                    return 0
                end
                """;

        DefaultRedisScript<Long> script =
                new DefaultRedisScript<>(luaScript, Long.class);

        Long result = redisTemplate.execute(
                script,
                List.of(lockKey),
                token
        );

        return Long.valueOf(1).equals(result);
    }
}
