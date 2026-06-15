package com.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springdoc.core.properties.SwaggerUiConfigProperties;

import java.util.HashSet;
import java.util.Set;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
            // 🔹 Redirección de endpoints hacia tus puertos reales (Se envían con su ruta completa tal cual)
            .route("microservicio-ordenes", r -> r.path("/api/ordenes/**").uri("http://localhost:8084"))
            .route("microservicio-productos", r -> r.path("/api/productos/**").uri("http://localhost:8082")) // 🌟 Redirige manteniendo /api/productos
            .route("microservicio-clientes", r -> r.path("/api/clientes/**").uri("http://localhost:8083"))
                
            // 🔹 Mapeo de la documentación técnica (Limpia los prefijos y apunta a /v3/api-docs directamente)
            .route("docs-ordenes", r -> r.path("/micro3/v3/api-docs")
                    .filters(f -> f.rewritePath("/micro3/(?<segment>.*)", "/${segment}"))
                    .uri("http://localhost:8084"))
            
            .route("docs-productos", r -> r.path("/productos/v3/api-docs")
                    .filters(f -> f.rewritePath("/productos/(?<segment>.*)", "/${segment}"))
                    .uri("http://localhost:8082"))
            
            .route("docs-clientes", r -> r.path("/clientes/v3/api-docs")
                    .filters(f -> f.rewritePath("/clientes/(?<segment>.*)", "/${segment}"))
                    .uri("http://localhost:8083"))
            .build();
    }

    @Bean
    public Set<SwaggerUiConfigProperties.SwaggerUrl> apis(SwaggerUiConfigProperties swaggerUiConfigProperties) {
        Set<SwaggerUiConfigProperties.SwaggerUrl> urls = new HashSet<>();
        
        SwaggerUiConfigProperties.SwaggerUrl ordenesUrl = new SwaggerUiConfigProperties.SwaggerUrl();
        ordenesUrl.setName("Microservicio Órdenes");
        ordenesUrl.setUrl("/micro3/v3/api-docs");
        urls.add(ordenesUrl);
        
        SwaggerUiConfigProperties.SwaggerUrl productosUrl = new SwaggerUiConfigProperties.SwaggerUrl();
        productosUrl.setName("Microservicio Productos");
        productosUrl.setUrl("/productos/v3/api-docs");
        urls.add(productosUrl);

        SwaggerUiConfigProperties.SwaggerUrl clientesUrl = new SwaggerUiConfigProperties.SwaggerUrl();
        clientesUrl.setName("Microservicio Clientes");
        clientesUrl.setUrl("/clientes/v3/api-docs");
        urls.add(clientesUrl);
        
        swaggerUiConfigProperties.setUrls(urls);
        return urls;
    }
}