# Productos API 🛒

API REST para la gestión de productos usando **Spring Boot**, **Spring Data JPA** y **H2 Database**.  
Implementa un CRUD completo (crear, leer, actualizar y eliminar productos) y está pensada como actividad académica de backend.

---

## ✅ Objetivo del proyecto

- Exponer una API REST para administrar productos.
- Usar una arquitectura por capas:
  - `model` (entidad)
  - `repositories` (acceso a datos)
  - `services` (lógica de negocio)
  - `controllers` (endpoints REST)
- Persistir la información en una base de datos relacional H2.
- Probar los endpoints con **Postman**.

---

## 🧱 Tecnologías utilizadas

- Java 17  
- Spring Boot 3.x  
  - spring-boot-starter-web  
  - spring-boot-starter-data-jpa  
- Base de datos **H2** (modo archivo)  
- Maven  
- Postman (extensión en VS Code)

---

## Entidad Producto

private Long id;
private String nombre;
private String descripcion;
private Double precio;

---

## 🗄️ Configuración de la base de datos H2

En src/main/resources/application.properties:

spring.application.name=productos-api

spring.datasource.url=jdbc:h2:file:./data/productosdb;DB_CLOSE_ON_EXIT=FALSE;DB_CLOSE_DELAY=-1
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

## La base H2 se guarda en un archivo en la carpeta data/.

La consola de H2 está disponible en:
http://localhost:8080/h2-console

Para conectarse en la consola:

JDBC URL: jdbc:h2:file:./data/productosdb;DB_CLOSE_ON_EXIT=FALSE;DB_CLOSE_DELAY=-1

User: sa

Password: (vacío)

---

## ▶️ Cómo ejecutar el proyecto

Desde la raíz del proyecto (donde está pom.xml):

# Windows
.\mvnw spring-boot:run

# Linux / Mac
./mvnw spring-boot:run

La aplicación se levanta en:
http://localhost:8080

---
## 🌐 Endpoints de la API

Base URL: http://localhost:8080/api/productos

1. Listar todos los productos

GET /api/productos

Respuesta (200 OK):

[
  {
    "id": 1,
    "nombre": "Lapiz",
    "descripcion": "Lapiz negro HB",
    "precio": 1500.0
  }
]


2. Obtener un producto por id

GET /api/productos/{id}

Ejemplo: /api/productos/1

Si existe → 200 OK con el producto.

Si no existe → 404 Not Found.

3. Crear un nuevo producto

POST /api/productos

Body (JSON):

{
  "nombre": "Cuaderno",
  "descripcion": "Cuaderno cuadriculado 100 hojas",
  "precio": 8500
}


Respuesta (200 OK o 201) con el producto creado:

{
  "id": 2,
  "nombre": "Cuaderno",
  "descripcion": "Cuaderno cuadriculado 100 hojas",
  "precio": 8500.0
}


4. Actualizar un producto existente

PUT /api/productos/{id}

Ejemplo: /api/productos/1

Body (JSON):
{
  "nombre": "Lapiz azul",
  "descripcion": "Lapiz azul punta fina",
  "precio": 1800
}


Si existe → 200 OK con el producto actualizado.

Si no existe → 404 Not Found.

5. Eliminar un producto

DELETE /api/productos/{id}

Ejemplo: /api/productos/1

Si existe → 204 No Content.

Si no existe → 404 Not Found.

---

## 🧪 Pruebas con Postman

Se recomienda crear una colección llamada “Productos API” con los siguientes requests:

GET http://localhost:8080/api/productos

GET http://localhost:8080/api/productos/1

POST http://localhost:8080/api/productos

PUT http://localhost:8080/api/productos/1

DELETE http://localhost:8080/api/productos/1

Orden sugerido para la demo:

Hacer un POST para crear un producto.

Ver el resultado con GET /api/productos.

Actualizarlo con PUT.

Eliminarlo con DELETE.

Mostrar en H2 Console el resultado de:

SELECT * FROM PRODUCTOS;

## 📌 Notas

El proyecto está pensado como ejercicio de práctica para backend con Spring Boot.

La base de datos H2 en modo archivo permite que los datos persistan entre ejecuciones de la aplicación.

La arquitectura por capas facilita la separación entre controladores, servicios, repositorios y modelo de datos.

## 📁 Estructura principal del proyecto

```text
src/main/java/co/edu/poli/productos_api/
 ├── model/
 │   └── Producto.java
 ├── repositories/
 │   └── ProductoRepository.java
 ├── services/
 │   ├── ProductoService.java
 │   └── ProductoServiceImpl.java
 ├── controllers/
 │   └── ProductoController.java
 └── ProductosApiApplication.java

src/main/resources/
 └── application.properties


