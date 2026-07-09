package com.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiGatewayApplication {
    public static void main(String[] args) {
        
        System.setProperty("server.port", "8081");
        System.setProperty("spring.application.name", "api-gateway");
        System.setProperty("springdoc.swagger-ui.use-root-path", "true");
        
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}