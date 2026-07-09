# Sistema de Microservicios - Gestión de Tienda (Fase 2: API Gateway & Swagger UI)

## Estudiantes
* Martin Fernandez Urbina
* Matias Yanac
* Ignacio González

## Descripción del Proyecto
Este sistema consiste en una arquitectura robusta de **10 microservicios** desacoplados que gestionan el dominio completo de una tienda en línea. Toda la comunicación externa se encuentra centralizada a través de un **API Gateway** (Puerto 8081) como único punto de entrada perimetral. El ecosistema cuenta con documentación viva y unificada mediante **Swagger UI** y un sistema global de captura de excepciones para garantizar la resiliencia del backend.

---

## 🗄️ Arquitectura de Base de Datos y Mapeo de Tablas
Para optimizar el rendimiento y la administración en el entorno local (**Laragon / MySQL**), los 10 microservicios se agrupan de forma estratégica en **3 bases de datos principales**. Las tablas se generan automáticamente mediante Hibernate (`ddl-auto=update`):

### 1. `bd_clientes_soporte`
* **`clientes-service`** ➔ Tabla: `cli_clientes`
* **`soporte-service`** ➔ Tablas: `sop_tickets`, `sop_historial`
* **`reviews-service`** ➔ Tablas: `rev_comentarios`, `rev_calificaciones`

### 2. `bd_productos_inventario`
* **`producto-service`** ➔ Tablas: `prod_productos`, `prod_categorias`
* **`inventario-service`** ➔ Tablas: `inv_stock`, `inv_bodega`
* **`envios-service`** ➔ Tablas: `env_despachos`, `env_seguimiento`
* **`proveedores-service`** ➔ Tablas: `prov_proveedores`, `prov_contactos`

### 3. `bd_ventas_transacciones`
* **`ordenes-service`** ➔ Tabla: `ord_ordenes`
* **`pagos-service`** ➔ Tablas: `pag_transacciones`, `pag_metodos`
* **`cupones-service`** ➔ Tablas: `cup_codigos`, `cup_usos` 

---

## 🗺️ Listado de Componentes, Puertos y Rutas del Gateway

Para interactuar con el sistema a través de Postman, Front-end o Swagger, **todas las peticiones deben dirigirse al puerto del API Gateway (8081)**. El Gateway se encarga del ruteo interno de la siguiente manera:

| Componente / Microservicio | Puerto Interno | Ruta Base en el API Gateway (Puerto 8081) | Estado |
|----------------------------|----------------|-------------------------------------------|--------|
| 🌐 **API Gateway** | `8081`         | `http://localhost:8081/`                  | 🔥 **ACTIVO** |
| 👤 Clientes                | `8083`         | `http://localhost:8081/api/clientes`      | ✅ Listo |
| 📦 Producto-service        | `8082`         | `http://localhost:8081/api/productos`     | ✅ Listo |
| 🛒 Órdenes                 | `8084`         | `http://localhost:8081/api/ordenes`       | ✅ Listo |
| 🏪 Inventario-service      | `8085`         | `http://localhost:8081/api/inventario`    | ✅ Listo |
| 💳 Pagos-service           | `8086`         | `http://localhost:8081/api/pagos`         | ✅ Listo |
| 🚀 Envíos-service          | `8087`         | `http://localhost:8081/api/envios`        | ✅ Listo |
| 🛠️ Soporte-service         | `8080`         | `http://localhost:8081/api/soporte`       | ✅ Listo |
| ⭐ Reviews-service         | `8070`         | `http://localhost:8081/api/reviews`       | ✅ Listo |
| 🚚 Proveedores-service     | `8089`         | `http://localhost:8081/api/proveedores`   | ✅ Listo |
| 🎫 Cupones-service         | `8090`         | `http://localhost:8081/api/cupones`       | ✅ Listo |

---

## 📖 Documentación Interactiva Swagger UI
Para visualizar los endpoints, esquemas de datos y ejecutar pruebas HTTP directamente desde el navegador, ingresa a la consola centralizada:

👉 **URL de Swagger UI:** [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)

*(Usa el menú desplegable "Select a definition" arriba a la derecha de la pantalla para alternar de forma interactiva entre la documentación técnica de cada microservicio).*

---

## 📋 Modelos de Datos para Pruebas Rápidas (JSON)

### 1. Crear un Cliente (Modelo Plano)
`POST http://localhost:8081/api/clientes`
```json
{
    "nombre": "Juan",
    "apellidos": "Pérez",
    "rut": "12345678-9",
    "telefono": "+56912345678",
    "email": "juan.perez@email.com"
}33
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
