package com.ecomind.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * EcoMind AI 网关服务启动类
 *
 * 职责：统一入口、路由转发、鉴权校验、限流熔断、日志记录
 */
@EnableDiscoveryClient
@SpringBootApplication
public class EcoGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcoGatewayApplication.class, args);
        System.out.println("[EcoMind AI] Gateway Service started successfully. Port: 8080");
    }
}
