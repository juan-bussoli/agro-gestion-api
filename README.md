# API de Gestión Agrícola (Agro-Gestión API) 🌱

API RESTful desarrollada con **Spring Boot** para la gestión de lotes agrícolas, permitiendo operaciones CRUD (Crear, Leer, Actualizar, Borrar) sobre la información de cultivos y superficies.

Este proyecto fue creado como parte de mi portafolio profesional para demostrar mis habilidades en el desarrollo backend con Java y el ecosistema Spring.

---

## 🚀 Características Principales

* **API RESTful Completa:** Endpoints para la gestión integral de lotes (CRUD).
* **Documentación Automática:** Implementación de **Swagger (OpenAPI)** para una documentación de API interactiva y clara.
* **Base de Datos en Memoria:** Configurado con **H2 Database** para facilitar las pruebas y la ejecución sin necesidad de un motor de BD externo.
* **Mapeo Objeto-Relacional:** Uso de **Spring Data JPA** (Hibernate) para la persistencia de datos.

---

## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 17
* **Framework:** Spring Boot 3
* **Persistencia:** Spring Data JPA, Hibernate
* **Base de Datos:** H2 Database (en memoria)
* **Documentación:** SpringDoc OpenAPI (Swagger 3)
* **Build Tool:** Maven
* **Utilitarios:** Lombok

---

## 📋 Endpoints Disponibles

La URL base para la API es `/api/v1/lotes`.

| Método HTTP | Endpoint | Descripción |
| :--- | :--- | :--- |
| `POST` | `/api/v1/lotes` | Crea un nuevo lote. |
| `GET` | `/api/v1/lotes` | Obtiene una lista de todos los lotes. |
| `GET` | `/api/v1/lotes/{id}` | Obtiene un lote específico por su ID. |
| `PUT` | `/api/v1/lotes/{id}/estado` | Actualiza el estado de un lote (Ej: de `SEMBRADO` a `COSECHADO`). |

---

## 🏃 Cómo Ejecutar el Proyecto

1.  **Clonar el Repositorio:**
    ```bash
    git clone [https://github.com/juan-bussoli/agro-gestion-api.git](https://github.com/juan-bussoli/agro-gestion-api.git)
    ```

2.  **Navegar a la Carpeta:**
    ```bash
    cd agro-gestion-api
    ```

3.  **Ejecutar con Maven:**
    (Asegurate de tener Java 17+ y Maven instalados)
    ```bash
    ./mvnw spring-boot:run
    ```

4.  **¡Listo!** La aplicación estará corriendo en `http://localhost:8080`.

---

## 🧪 Pruebas y Documentación

Una vez que la aplicación esté en ejecución, podés probarla de dos maneras:

### 1. Documentación Interactiva (Swagger UI)

Accedé a la documentación generada automáticamente para probar cada endpoint en vivo:
➡️ **`http://localhost:8080/swagger-ui.html`**

### 2. Consola de Base de Datos (H2)

Podés espiar la base de datos en memoria para ver los datos guardados:
➡️ **`http://localhost:8080/h2-console`**

**Importante:** Usá la siguiente configuración para conectarte:
* **Driver Class:** `org.h2.Driver`
* **JDBC URL:** `jdbc:h2:mem:agrodb`
* **User Name:** `sa`
* **Password:** (dejar vacío)
