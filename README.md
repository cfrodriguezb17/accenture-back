# API de Gestión de Franquicias

Esta aplicación es una API RESTful desarrollada con Spring Boot para la gestión de franquicias, sucursales y productos. Permite administrar el inventario y obtener reportes de stock.

## 🚀 Despliegue

A continuación se detallan los pasos para desplegar la aplicación.

### Prerrequisitos

- **Java 21** (si se ejecuta manualmente)
- **Maven** (para construir el proyecto)
- **Docker** y **Docker Compose** (recomendado para despliegue rápido)

### Opción 1: Despliegue con Docker (Recomendado)

Esta opción levanta tanto la aplicación como la base de datos PostgreSQL automáticamente.

1.  Asegúrese de tener Docker en ejecución.
2.  En la raíz del proyecto, ejecute:

    ```bash
    docker-compose up --build
    ```

Esto construirá la imagen de la aplicación y levantará los contenedores necesarios. La API estará disponible en `http://localhost:8080`.

### Opción 2: Despliegue Manual

Si prefiere ejecutar la aplicación localmente sin Docker para el backend (necesitará una base de datos PostgreSQL corriendo):

1.  **Configurar Base de Datos**:

    - Asegúrese de tener PostgreSQL ejecutándose en el puerto `5432`.
    - Cree una base de datos llamada `franquiciadb`.
    - Configure las credenciales en `application.properties` o mediante variables de entorno.

2.  **Construir el proyecto**:

    ```bash
    mvn clean package
    ```

3.  **Ejecutar el JAR**:

    ```bash
    java -jar target/*.jar
    ```

---

## 📚 Documentación de la API

La API expone los siguientes endpoints para la gestión de recursos.

### 🏢 Franquicias

#### Crear una Franquicia

Crea una nueva franquicia.

- **URL**: `/api/v1/franquicias`
- **Método**: `POST`
- **Body (JSON)**:
  ```json
  {
    "nombre": "Nombre de la Franquicia"
  }
  ```
- **Respuesta Exitosa**: Objeto `Franquicia` creado.

#### Modificar Nombre de Franquicia

Actualiza el nombre de una franquicia existente.

- **URL**: `/api/v1/franquicias/{id}`
- **Método**: `PATCH`
- **Body (JSON)**:
  ```json
  {
    "nombre": "Nuevo Nombre"
  }
  ```

#### Reporte de Mayor Stock

Obtiene el producto con mayor stock por cada sucursal de una franquicia específica.

- **URL**: `/api/v1/franquicias/{idFranquicia}/reporte-max-stock`
- **Método**: `GET`
- **Respuesta Exitosa**: Lista de objetos `Producto` con mayor stock por sucursal.

### 🏪 Sucursales

#### Agregar Sucursal a Franquicia

Añade una nueva sucursal a una franquicia específica.

- **URL**: `/api/v1/franquicias/{id}/sucursales`
- **Método**: `POST`
- **Body (JSON)**:
  ```json
  {
    "nombre": "Nombre de la Sucursal"
  }
  ```

#### Modificar Nombre de Sucursal

Actualiza el nombre de una sucursal existente.

- **URL**: `/api/v1/franquicias/sucursales/{idSucursal}`
- **Método**: `PATCH`
- **Body (JSON)**:
  ```json
  {
    "nombre": "Nuevo Nombre Sucursal"
  }
  ```

### 📦 Productos

#### Agregar Producto a Sucursal

Añade un nuevo producto a una sucursal específica.

- **URL**: `/api/v1/franquicias/sucursales/{idSucursal}/productos`
- **Método**: `POST`
- **Body (JSON)**:
  ```json
  {
    "nombre": "Nombre del Producto",
    "stock": 100
  }
  ```

#### Eliminar Producto

Elimina un producto del sistema.

- **URL**: `/api/v1/franquicias/productos/{idProducto}`
- **Método**: `DELETE`
- **Respuesta**: 204 No Content.

#### Modificar Stock de Producto

Actualiza la cantidad de stock de un producto.

- **URL**: `/api/v1/franquicias/productos/{idProducto}/stock`
- **Método**: `PATCH`
- **Body (JSON)**:
  ```json
  {
    "stock": 150
  }
  ```

#### Modificar Nombre de Producto

Actualiza el nombre de un producto.

- **URL**: `/api/v1/franquicias/productos/{idProducto}/nombre`
- **Método**: `PATCH`
- **Body (JSON)**:
  ```json
  {
    "nombre": "Nuevo Nombre Producto"
  }
  ```
