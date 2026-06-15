# Sistema de Microservicios - Gestión de Tienda (Fase 2: API Gateway & Swagger)

## Estudiantes
* Martin Fernandez Urbina
* Matias Yanac
* Ignacio González

---

 Descripción del Proyecto
Este sistema consiste en una arquitectura de 3 microservicios separados e independientes que gestionan el dominio de una tienda en línea. En esta nueva fase, se ha integrado un **API Gateway** como único punto de entrada para centralizar el flujo de peticiones y se implementó **Swagger UI** para la documentación unificada e interactiva de todo el ecosistema.

 Arquitectura de Base de Datos
Cada microservicio se conecta de forma independiente a su propia base de datos a través de **Laragon / MySQL**:
* `bd_productos` (Gestionada por `producto-service`)
* `bd_clientes`
* `bd_ordenes`

> **Nota de conexión:** Las bases de datos deben crearse previamente en Laragon. Los microservicios están configurados con Hibernate en modo `update` para generar las tablas automáticamente al iniciar el sistema.

---

Listado de Componentes y Puertos

| Componente / Servicio | Puerto Local | Descripción |
| :--- | :---: | :--- |
| **API Gateway** | `8081` | Enrutador perimetral centralizado y unificador de Swagger. |
| **Producto Service** | `8082` | Gestión del catálogo de productos y stock. |
| **Clientes Service** | `8083` | Administración y registro de clientes. |
| **Ordenes Service** | `8084` | Procesamiento e histórico de órdenes de compra. |

---

 Rutas Centralizadas del API Gateway (Producción/Pruebas)
Para interactuar con el sistema a través de herramientas como Postman, Thunder Client o el Front-end, ya no se le pega a los puertos individuales. **Toda petición debe pasar por el Gateway (`8081`)**:

* **Productos:** `http://localhost:8081/api/productos`
* **Clientes:** `http://localhost:8081/api/clientes`
* **Órdenes:** `http://localhost:8081/api/ordenes`

---

 Documentación Interactiva Swagger UI
Para visualizar la documentación técnica y ejecutar pruebas directamente desde el navegador sin necesidad de software externo, ingresar a la consola unificada:

👉 **URL de Swagger UI:** [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)

*(Dentro de la interfaz, usar el menú desplegable "Select a definition" arriba a la derecha para alternar entre la documentación de cada microservicio).*

---

 Modelos de Datos para Pruebas 

### 1. Crear un Cliente
* **POST** `http://localhost:8081/api/clientes`
```json
{
    "nombre": "Juan",
    "apellido": "Pérez",
    "rut": "12345678-9",
    "telefono": "+56912345678",
    "email": "juan.perez@email.com"
}

2. Crear un Producto
POST http://localhost:8081/api/productos

JSON
{
    "nombre": "Teclado Mecanico",
    "precio": 45000,
    "cantidad": 10
}

Crear una Órden (Utiliza las IDs únicas de clientes y productos)
POST http://localhost:8081/api/ordenes

JSON
{
    "clienteId": 1,
    "productoId": 1,
    "cantidad": 2
}
Modificar una Órden
PUT http://localhost:8081/api/ordenes/1

JSON
{
    "cantidad": 5,
    "estado": "enviado"
}