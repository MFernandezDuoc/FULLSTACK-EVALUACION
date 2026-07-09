package com.proveedores.proveedores_service; 

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.List;

@SpringBootApplication
public class ProveedoresServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProveedoresServiceApplication.class, args);
    }

    @Bean
    public OpenAPI customOpenAPI() {
        Server gatewayServer = new Server();
        gatewayServer.setUrl("http://localhost:8081");
        gatewayServer.setDescription("Ruta API Gateway");
        
        return new OpenAPI().servers(List.of(gatewayServer));
    }
}