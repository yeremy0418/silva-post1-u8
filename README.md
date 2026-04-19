# Inventario CQRS - clean-pedidos

Proyecto Spring Boot con Maven que implementa separación Command Query Responsibility Segregation (CQRS) para gestión de inventario.

## 1. Arquitectura implementada

Se separa escritura y lectura para evitar dependencias cruzadas entre cambios de estado y consultas.

- Dominio: reglas de negocio puras
- Command side: comandos y handlers para modificar estado
- Query side: consultas y handlers para solo lectura
- Adapter web: controlador HTTP
- Adapter persistence: repositorio en memoria para pruebas de checkpoints

### Diagrama de flujo CQRS

~~~mermaid
flowchart LR
  A[Cliente HTTP] --> B[ProductoController]

  B --> C1[AgregarProductoHandler]
  B --> C2[ActualizarStockHandler]
  B --> C3[EliminarProductoHandler]

  B --> Q1[BuscarProductoQueryHandler]
  B --> Q2[ListarProductosQueryHandler]

  C1 --> WR[ProductoWriteRepository]
  C2 --> WR
  C3 --> WR

  Q1 --> RR[ProductoReadRepository]
  Q2 --> RR

  WR --> M[(InMemoryProductoRepository)]
  RR --> M

  C1 --> D[Dominio Producto]
  C2 --> D
~~~

## 2. Estructura de paquetes

- src/main/java/com/example/inventariocqrs/domain
- src/main/java/com/example/inventariocqrs/command
- src/main/java/com/example/inventariocqrs/command/handler
- src/main/java/com/example/inventariocqrs/command/repository
- src/main/java/com/example/inventariocqrs/query
- src/main/java/com/example/inventariocqrs/query/handler
- src/main/java/com/example/inventariocqrs/query/model
- src/main/java/com/example/inventariocqrs/query/repository
- src/main/java/com/example/inventariocqrs/adapter/web
- src/main/java/com/example/inventariocqrs/adapter/persistence

## 3. Ejecución

### Requisitos

- Java 17+
- Maven Wrapper incluido en el proyecto

### Ejecutar aplicación

En Windows (PowerShell o CMD):

~~~bash
.\mvnw spring-boot:run
~~~

En bash:

~~~bash
./mvnw spring-boot:run
~~~

Base URL local:

- http://localhost:8080

## 4. Endpoints

- POST /api/inventario/productos
- PATCH /api/inventario/productos/{id}/stock
- DELETE /api/inventario/productos/{id}
- GET /api/inventario/productos
- GET /api/inventario/productos/{id}

## 5. Verificación de checkpoints

### Checkpoint 1

POST /api/inventario/productos crea producto y retorna 201 con productoId.

![Checkpoint 1](capturas/checkpoint-01-post-crear-producto-201.png)

### Checkpoint 2

PATCH /api/inventario/productos/{id}/stock con delta positivo incrementa stock.

![Checkpoint 2](capturas/checkpoint-02-patch-incrementar-stock-200.png)

### Checkpoint 3

PATCH con delta que excede stock retorna 400 (StockInsuficienteException mapeada a Bad Request).

![Checkpoint 3](capturas/checkpoint-03-patch-stock-insuficiente-400.png)

### Checkpoint 4

GET /api/inventario/productos retorna ProductoView con estadoStock calculado (DISPONIBLE, BAJO, AGOTADO).

![Checkpoint 4](capturas/checkpoint-04-get-productos-estado-stock.png)

### Checkpoint 5

GET /api/inventario/productos?soloDisponibles=true excluye productos con stock 0.

![Checkpoint 5](capturas/checkpoint-05-get-solo-disponibles.png)

## 6. Commits descriptivos (mínimo 3)

Commits recientes del progreso:

1. 13ce780 - feat(cqrs): wiring repositorio en memoria y manejo 400 de stock
2. 3fae25a - Implementar gestión de productos: agregar, actualizar y eliminar productos en el inventario
3. 3b7cebe - Agregar clases y comandos iniciales para la gestión de productos en el sistema de inventario

## 7. Criterios de estilo y convenciones

- Convenciones Java respetadas: clases en PascalCase, métodos en camelCase, paquetes en minúscula.
- Separación CQRS explícita por paquetes.
- Sin dependencias cruzadas indebidas entre command y query handlers.
- Manejo de error de negocio para stock insuficiente con respuesta HTTP 400.
