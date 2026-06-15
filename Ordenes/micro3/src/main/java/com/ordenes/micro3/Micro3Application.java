package com.ordenes.micro3;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import java.util.List;

@SpringBootApplication
public class Micro3Application {

    public static void main(String[] args) {
        SpringApplication.run(Micro3Application.class, args);
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    
    @Bean
    public OpenAPI customOpenAPI() {
        Server gatewayServer = new Server();
        gatewayServer.setUrl("http://localhost:8081");
        gatewayServer.setDescription("Ruta API Gateway");
        
        return new OpenAPI().servers(List.of(gatewayServer));
    }
}