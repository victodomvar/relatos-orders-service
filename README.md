# relatos-orders-service

Microservicio de ordenes de compra de Relatos de Papel construido con Spring Boot, Spring Web, Spring Data JPA, H2, PostgreSQL con perfil `postgres`, Eureka Discovery Client, OpenFeign y Actuator.

## Requisitos

- Java 17
- Maven 3.9+
- Eureka Server en `http://localhost:8761/eureka`
- `catalogue-service` arrancado y registrado en Eureka

## Orden de arranque

1. `relatos-eureka-server`
2. `relatos-catalogue-service`
3. `relatos-orders-service`

## Ejecutar

Desde esta carpeta:

```bash
mvn spring-boot:run
```

Con PostgreSQL, arranca primero la base de datos desde `../database` y despues ejecuta:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=postgres
```

El perfil `postgres` usa `jdbc:postgresql://localhost:5432/orders_db`, valida el esquema existente y desactiva la inicializacion SQL de Spring porque la tabla `purchase_orders` se crea desde los scripts de `database/init`.

O compilar y ejecutar el JAR:

```bash
mvn clean package
java -jar target/relatos-orders-service-0.0.1-SNAPSHOT.jar
```

El servicio arranca en `http://localhost:8082` y se registra en Eureka con el nombre `orders-service`.

## Endpoints

- `GET /api/orders`: lista ordenes.
- `GET /api/orders/{id}`: obtiene una orden por id.
- `POST /api/orders`: crea una orden consultando el precio del libro en `catalogue-service`.
- `DELETE /api/orders/{id}`: elimina una orden.
- `GET /actuator/health`: estado del servicio.
- `GET /h2-console`: consola H2, JDBC URL `jdbc:h2:mem:ordersdb`, usuario `sa`, password vacio.
- PostgreSQL: JDBC URL `jdbc:postgresql://localhost:5432/orders_db`, usuario `relatos`, password `relatos`.

## Ejemplos curl

Crear una orden:

```bash
curl -i -X POST http://localhost:8082/api/orders \
  -H "Content-Type: application/json" \
  -d '{"bookId":1,"customerEmail":"cliente@example.com","quantity":2}'
```

Listar ordenes:

```bash
curl http://localhost:8082/api/orders
```

Obtener una orden:

```bash
curl http://localhost:8082/api/orders/1
```

Eliminar una orden:

```bash
curl -i -X DELETE http://localhost:8082/api/orders/1
```

Si `catalogue-service` devuelve `404` para el libro indicado, `orders-service` responde tambien con `404`.
