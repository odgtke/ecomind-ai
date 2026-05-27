package com.ecomind.notify;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * EcoMind AI 消息通知服务启动类
 *
 * 职责：消息发送、通知管理、模板管理、推送渠道
 */
@EnableDiscoveryClient
@SpringBootApplication(scanBasePackages = {"com.ecomind.notify", "com.ecomind.common"})
public class EcoNotifyApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcoNotifyApplication.class, args);
        System.out.println("[EcoMind AI] Notify Service started successfully. Port: 9207");
    }
}
