package com.ecomind.ai;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * EcoMind AI 报告生成服务启动类
 *
 * 职责：报告模板管理、AI 报告生成、报告审核、数据填充
 */
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.ecomind")
@MapperScan("com.ecomind.ai.mapper")
@SpringBootApplication(scanBasePackages = {"com.ecomind.ai", "com.ecomind.common"})
public class EcoAiReportApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcoAiReportApplication.class, args);
        System.out.println("[EcoMind AI] AI Report Service started successfully. Port: 9203");
    }
}
