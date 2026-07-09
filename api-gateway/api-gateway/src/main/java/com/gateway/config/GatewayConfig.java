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
            .route("microservicio-ordenes", r -> r.path("/api/ordenes/**").uri("http://localhost:8084"))
            .route("microservicio-productos", r -> r.path("/api/productos/**").uri("http://localhost:8082"))
            .route("microservicio-clientes", r -> r.path("/api/clientes/**").uri("http://localhost:8083"))
            .route("microservicio-inventario", r -> r.path("/api/inventario/**").uri("http://localhost:8085"))
            .route("microservicio-proveedores", r -> r.path("/api/proveedores/**").uri("http://localhost:8089"))
            .route("microservicio-pagos", r -> r.path("/api/pagos/**").uri("http://localhost:8086"))
            .route("microservicio-envios", r -> r.path("/api/envios/**").uri("http://localhost:8087"))
            .route("microservicio-cupones", r -> r.path("/api/cupones/**").uri("http://localhost:8090"))
            .route("microservicio-soporte", r -> r.path("/api/soporte/**").uri("http://localhost:8088"))
            .route("microservicio-reviews", r -> r.path("/api/reviews/**").uri("http://localhost:8091"))
                
            .route("docs-ordenes", r -> r.path("/micro3/v3/api-docs")
                    .filters(f -> f.rewritePath("/micro3/(?<segment>.*)", "/${segment}"))
                    .uri("http://localhost:8084"))
            
            .route("docs-productos", r -> r.path("/productos/v3/api-docs")
                    .filters(f -> f.rewritePath("/productos/(?<segment>.*)", "/${segment}"))
                    .uri("http://localhost:8082"))
            
            .route("docs-clientes", r -> r.path("/clientes/v3/api-docs")
                    .filters(f -> f.rewritePath("/clientes/(?<segment>.*)", "/${segment}"))
                    .uri("http://localhost:8083"))
            
            .route("docs-inventario", r -> r.path("/inventario/v3/api-docs") 
                    .filters(f -> f.rewritePath("/inventario/(?<segment>.*)", "/${segment}"))
                    .uri("http://localhost:8085"))
            
            .route("docs-proveedores", r -> r.path("/proveedores/v3/api-docs") 
                    .filters(f -> f.rewritePath("/proveedores/(?<segment>.*)", "/${segment}"))
                    .uri("http://localhost:8089"))

            .route("docs-pagos", r -> r.path("/pagos/v3/api-docs") 
                    .filters(f -> f.rewritePath("/pagos/(?<segment>.*)", "/${segment}"))
                    .uri("http://localhost:8086"))

            .route("docs-envios", r -> r.path("/envios/v3/api-docs") 
                    .filters(f -> f.rewritePath("/envios/(?<segment>.*)", "/${segment}"))
                    .uri("http://localhost:8087"))

            .route("docs-cupones", r -> r.path("/cupones/v3/api-docs") 
                    .filters(f -> f.rewritePath("/cupones/(?<segment>.*)", "/${segment}"))
                    .uri("http://localhost:8090"))

            .route("docs-soporte", r -> r.path("/soporte/v3/api-docs") 
                    .filters(f -> f.rewritePath("/soporte/(?<segment>.*)", "/${segment}"))
                    .uri("http://localhost:8088"))

            .route("docs-reviews", r -> r.path("/reviews/v3/api-docs") 
                    .filters(f -> f.rewritePath("/reviews/(?<segment>.*)", "/${segment}"))
                    .uri("http://localhost:8091"))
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

        SwaggerUiConfigProperties.SwaggerUrl inventarioUrl = new SwaggerUiConfigProperties.SwaggerUrl();
        inventarioUrl.setName("Microservicio Inventario");
        inventarioUrl.setUrl("/inventario/v3/api-docs");
        urls.add(inventarioUrl);
        
        SwaggerUiConfigProperties.SwaggerUrl proveedoresUrl = new SwaggerUiConfigProperties.SwaggerUrl();
        proveedoresUrl.setName("Microservicio Proveedores");
        proveedoresUrl.setUrl("/proveedores/v3/api-docs");
        urls.add(proveedoresUrl);

        SwaggerUiConfigProperties.SwaggerUrl pagosUrl = new SwaggerUiConfigProperties.SwaggerUrl();
        pagosUrl.setName("Microservicio Pagos");
        pagosUrl.setUrl("/pagos/v3/api-docs");
        urls.add(pagosUrl);

        SwaggerUiConfigProperties.SwaggerUrl enviosUrl = new SwaggerUiConfigProperties.SwaggerUrl();
        enviosUrl.setName("Microservicio Envíos");
        enviosUrl.setUrl("/envios/v3/api-docs");
        urls.add(enviosUrl);

        SwaggerUiConfigProperties.SwaggerUrl cuponesUrl = new SwaggerUiConfigProperties.SwaggerUrl();
        cuponesUrl.setName("Microservicio Cupones");
        cuponesUrl.setUrl("/cupones/v3/api-docs");
        urls.add(cuponesUrl);

        SwaggerUiConfigProperties.SwaggerUrl soporteUrl = new SwaggerUiConfigProperties.SwaggerUrl();
        soporteUrl.setName("Microservicio Soporte");
        soporteUrl.setUrl("/soporte/v3/api-docs");
        urls.add(soporteUrl);

        SwaggerUiConfigProperties.SwaggerUrl reviewsUrl = new SwaggerUiConfigProperties.SwaggerUrl();
        reviewsUrl.setName("Microservicio Reviews");
        reviewsUrl.setUrl("/reviews/v3/api-docs");
        urls.add(reviewsUrl);
        
        swaggerUiConfigProperties.setUrls(urls);
        return urls;
    }
}