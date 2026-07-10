package com.chipswu.account;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.core.env.ConfigurableEnvironment;

@EnableFeignClients
@MapperScan("com.chipswu.account.mapper")
@ComponentScan("com.chipswu")
@EnableDiscoveryClient  // 启用注册中心发现
@Slf4j
@SpringBootApplication
public class AccountServerApplication {
    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(AccountServerApplication.class);
        ConfigurableEnvironment environment = application.run(args).getEnvironment();
        log.info("【账户服务】启动成功......");
        log.info("地址：\thttp://127.0.0.1:{}{}",
                environment.getProperty("server.port"),
                environment.getProperty("server.servlet.context-path") == null ? "" : environment.getProperty("server.servlet.context-path"));
    }
}