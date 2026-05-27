package com.ecomind.supply;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * EcoMind AI 供应链服务启动类
 *
 * 职责：供应商管理、碳数据填报、催报通知、碳绩效评级
 */
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.ecomind")
@SpringBootApplication(scanBasePackages = {"com.ecomind.supply", "com.ecomind.common"})
public class EcoSupplyChainApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcoSupplyChainApplication.class, args);
        System.out.println("[EcoMind AI] Supply Chain Service started successfully. Port: 9204");
    }
}
