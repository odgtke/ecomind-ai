package com.ecomind.carbon;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * EcoMind AI 碳核算服务启动类
 *
 * 职责：能耗数据采集、碳排放核算、排放因子管理、核算结果管理
 */
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.ecomind")
@MapperScan("com.ecomind.carbon.mapper")
@SpringBootApplication(scanBasePackages = {"com.ecomind.carbon", "com.ecomind.common"})
public class EcoCarbonApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcoCarbonApplication.class, args);
        System.out.println("[EcoMind AI] Carbon Service started successfully. Port: 9202");
    }
}
