package com.chipswu.account.config;

import lombok.Data;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Redisson 配置
 *
 * @author WuJiaJun
 */
@Configuration
@ConfigurationProperties(prefix = "spring.data.redis")
@Data
public class RedissonConfig {

    private String host;

    private Integer port;

    private Integer database;

    private String password;

    @Bean(destroyMethod = "shutdown") // 1. 确保优雅关闭
    public RedissonClient redissonClient() {
        Config config = new Config();
        // 2. 密码非空才设置，避免空密码认证失败
        if (password != null && !password.isBlank()) {
            config.setPassword(password);
        }
        config.useSingleServer()
                .setAddress("redis://" + host + ":" + port)
                .setDatabase(database != null ? database : 0);
        return Redisson.create(config);
    }
}