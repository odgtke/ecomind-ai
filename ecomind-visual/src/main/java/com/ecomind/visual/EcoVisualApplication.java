package com.ecomind.visual;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * EcoMind AI 数据可视化服务启动类
 *
 * 职责：仪表盘数据聚合、报表生成、实时数据推送
 */
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.ecomind")
@SpringBootApplication(scanBasePackages = {"com.ecomind.visual", "com.ecomind.common"})
public class EcoVisualApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcoVisualApplication.class, args);
        System.out.println("[EcoMind AI] Visual Service started successfully. Port: 9205");
    }
}
