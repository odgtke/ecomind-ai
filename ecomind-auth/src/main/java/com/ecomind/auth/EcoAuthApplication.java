package com.ecomind.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * EcoMind AI 认证中心启动类
 *
 * 职责：用户认证、令牌管理、权限校验、登录安全
 */
@EnableDiscoveryClient
@SpringBootApplication(scanBasePackages = {"com.ecomind.auth", "com.ecomind.common"})
public class EcoAuthApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcoAuthApplication.class, args);
        System.out.println("[EcoMind AI] Auth Service started successfully. Port: 9200");
    }
}
