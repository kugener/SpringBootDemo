package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 🔑 Spring Boot 启动类
 *
 * @SpringBootApplication 是一个组合注解，相当于：
 * @Configuration —— 标记这是配置类
 * @EnableAutoConfiguration —— 自动配置（核心！自动帮你配好各种组件）
 * @ComponentScan —— 扫描当前包及子包中的 Bean
 * <p>
 * 整个项目的入口，运行 main 方法即可启动内嵌的 Tomcat 服务器。
 */
@SpringBootApplication
public class SpringBootDemoApplication {

    public static void main(String[] args) {
        // 这一行代码背后做了：
        // 1. 创建 Spring 容器（IoC 容器）
        // 2. 自动扫描所有 @Component/@Service/@Controller 注解的类
        // 3. 启动内嵌 Tomcat 服务器（默认端口 8080）
        // 4. 加载 application.yml 配置
        SpringApplication.run(SpringBootDemoApplication.class, args);
        System.out.println("===========================================");
        System.out.println("  图书管理系统启动成功！");
        System.out.println("  API文档: http://localhost:8086/doc.html");
        System.out.println("  H2控制台: http://localhost:8086/h2-console");
        System.out.println("===========================================");
    }
}