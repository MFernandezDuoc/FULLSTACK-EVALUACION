# reviews-service

Microservicio Spring Boot para gestionar reviews de clientes.

## Requisitos
- Java 17+
- MySQL local con la base de datos `bd_clientes_soporte`
- Puerto del servicio: `8070`
- API Gateway esperado: `8081`

Las tablas se crean automáticamente con JPA/Hibernate usando `spring.jpa.hibernate.ddl-auto=update`, por lo que no hace falta un script `schema.sql` adicional.

## Endpoints principales
- GET `/api/reviews/health`
- GET `/api/reviews/comentarios`
- POST `/api/reviews/comentarios`
- GET `/api/reviews/comentarios/producto/{productoId}`
- GET `/api/reviews/calificaciones`
- POST `/api/reviews/calificaciones`
- GET `/api/reviews/calificaciones/producto/{productoId}`

## Ejecución
```bash
./mvnw spring-boot:run
```
