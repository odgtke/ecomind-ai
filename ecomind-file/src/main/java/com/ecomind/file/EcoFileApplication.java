package com.ecomind.file;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * EcoMind AI 文件服务启动类
 *
 * 职责：文件上传、下载、预览、存储管理
 */
@EnableDiscoveryClient
@SpringBootApplication(scanBasePackages = {"com.ecomind.file", "com.ecomind.common"})
public class EcoFileApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcoFileApplication.class, args);
        System.out.println("[EcoMind AI] File Service started successfully. Port: 9206");
    }
}
