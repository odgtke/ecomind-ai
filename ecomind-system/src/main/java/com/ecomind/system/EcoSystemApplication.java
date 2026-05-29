package com.ecomind.system;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 绿色低碳智慧管理平台 系统管理服务启动类
 *
 * 职责：用户管理、角色权限、组织架构、菜单管理、字典参数、操作日志
 */
@EnableDiscoveryClient
@EnableFeignClients(basePackages = "com.ecomind")
@MapperScan("com.ecomind.system.mapper")
@SpringBootApplication(scanBasePackages = {"com.ecomind.system", "com.ecomind.common"})
public class EcoSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(EcoSystemApplication.class, args);
        System.out.println("[绿色低碳智慧管理平台] System Service started successfully. Port: 9201");
    }
}
