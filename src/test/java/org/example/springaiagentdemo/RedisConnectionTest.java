package org.example.springaiagentdemo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class RedisConnectionTest {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Test
    void testRedisConnection() {

        // 写入
        redisTemplate.opsForValue()
                .set("spring-ai:test", "hello redis");

        // 读取
        String value = redisTemplate.opsForValue()
                .get("spring-ai:test");

        System.out.println("Redis value: " + value);

        assertEquals("hello redis", value);
    }


    @Test
    void testEnvironment1() {
        String apiKey = System.getenv("DEEPSEEK_API_KEY");

        System.out.println("API Key exists: " + (apiKey != null));
    }

}
