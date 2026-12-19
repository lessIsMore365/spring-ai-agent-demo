package org.example.springaiagentdemo;

import org.example.springaiagentdemo.lock.RedisDistributedLock;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class RedisDistributedLockTest {

    @Autowired
    private RedisDistributedLock distributedLock;

    @Test
    void testLock() {

        String lockKey = "knowledge:file:lock:test-001";

        // 第一次获取锁
        String tokenA = distributedLock.tryLock(
                lockKey,
                Duration.ofSeconds(30)
        );

        assertNotNull(tokenA);
        System.out.println("请求 A 获取锁成功：" + tokenA);

        // 第二次获取同一把锁
        String tokenB = distributedLock.tryLock(
                lockKey,
                Duration.ofSeconds(30)
        );

        assertNull(tokenB);
        System.out.println("请求 B 获取锁失败");

        // A 释放锁
        boolean unlockResult = distributedLock.unlock(lockKey, tokenA);

        assertTrue(unlockResult);
        System.out.println("请求 A 释放锁成功");

        // B 再次尝试获取锁
        tokenB = distributedLock.tryLock(
                lockKey,
                Duration.ofSeconds(30)
        );

        assertNotNull(tokenB);
        System.out.println("请求 B 再次获取锁成功：" + tokenB);

        // B 释放锁
        assertTrue(distributedLock.unlock(lockKey, tokenB));
    }





    @Test
    void testCannotUnlockOthersLock() {

        String lockKey = "knowledge:file:lock:test-002";

        String tokenA = distributedLock.tryLock(
                lockKey,
                Duration.ofSeconds(30)
        );

        assertNotNull(tokenA);

        // 假设请求 B 使用自己的 token 释放 A 的锁
        String fakeToken = "request-B-token";

        boolean result = distributedLock.unlock(lockKey, fakeToken);

        assertFalse(result);

        // A 的锁仍然存在，其他请求无法获取
        String tokenB = distributedLock.tryLock(
                lockKey,
                Duration.ofSeconds(30)
        );

        assertNull(tokenB);

        // A 正常释放
        assertTrue(distributedLock.unlock(lockKey, tokenA));
    }
}
