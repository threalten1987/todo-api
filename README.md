# 📝 To-Do REST API

API RESTful para la gestión de tareas (*To-Do List*) desarrollada con **Java** y **Spring Boot**. Incluye autenticación y autorización segura basada en **JSON Web Tokens (JWT)** y persistencia de datos en **MySQL** mediante **Spring Data JPA / Hibernate**.

---

## 🚀 Tecnologías Utilizadas

- **Java 26** (compatible con JDK 21+)
- **Spring Boot 4.x / 3.x**
  - Spring Web MVC
  - Spring Data JPA
  - Spring Security (Filtro JWT & Stateless Session)
- **MySQL Connector/J** & Hibernate ORM
- **JJWT (io.jsonwebtoken)** `0.12.6` para generación y validación de tokens JWT
- **Jakarta Validation API** para validación de datos de entrada
- **Lombok** para reducir código repetitivo (Getters, Setters, Builders, etc.)
- **Maven** como gestor de dependencias y construcción

---

## 📁 Estructura del Proyecto

```text
src/main/java/com/taraya/todo/
├── config/             # Configuración de Spring Security y Beans
├── controller/         # Controladores REST (Auth y Tareas)
├── dto/                # Data Transfer Objects (Requests y Responses)
├── exception/          # Manejo de excepciones personalizadas (ResourceNotFoundException)
├── mapper/             # Mapeo entre entidades y DTOs
├── model/              # Entidades JPA (User, Task)
├── repository/         # Repositorios JPA
├── security/           # Filtro de autenticación JWT y utilidades de firma/validación
├── service/            # Interfaces de servicios y su implementación (UserService, TaskService)
└── TodoApiApplication.java # Clase principal de arranque de Spring Boot
```

---

## ⚙️ Requisitos Previos

1. **Java Development Kit (JDK)** versión 21 o superior instalado.
2. **MySQL Server** en ejecución (versión 8.0+ recomendada).
3. **Maven** instalado (opcional, se incluye el Maven Wrapper `mvnw` / `mvnw.cmd`).
4. Herramienta para probar peticiones HTTP como **cURL**, **Postman**, **Insomnia** o la extensión REST Client de VS Code.

---

## 🛠️ Configuración y Puesta en Marcha

### 1. Base de Datos MySQL
Accede a tu servidor MySQL y crea la base de datos necesaria:

```sql
CREATE DATABASE tododb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. Configurar `application.properties`
Edita el archivo de configuración ubicado en `src/main/resources/application.properties` para ajustar tus credenciales de MySQL si difieren de las por defecto:

```properties
spring.application.name=todo-api

# Configuración de Base de Datos MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/tododb
spring.datasource.username=root
spring.datasource.password=admin
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Configuración JWT
app.jwt.secret=c2VjdXJlX2p3dF9zZWNyZXRfa2V5X2Zvcl90b2RvX2FwaV9hcHBsaWNhdGlvbl8yMDI2X3Zlcnlfc3Ryb25nX2FuZF9sb25nX2tleQ==
app.jwt.expiration=86400000

# Hibernate
spring.jpa.hibernate.ddl-auto=update
```

> **Nota:** Hibernate creará automáticamente las tablas `users` y `tasks` al iniciar la aplicación gracias a `spring.jpa.hibernate.ddl-auto=update`.

### 3. Compilar y Ejecutar la Aplicación

#### En Windows (PowerShell / CMD):
```powershell
.\mvnw.cmd spring-boot:run
```

#### En Linux / macOS:
```bash
./mvnw spring-boot:run
```

La aplicación arrancará por defecto en el puerto **`8080`**: `http://localhost:8080`.

---

## 📖 Documentación de la API y Ejemplos de Uso

### 🔓 Endpoints Públicos (Autenticación)

---

#### 1. Health Check
Comprueba el estado del servicio.

- **Método:** `GET`
- **Ruta:** `/auth/health`

**Ejemplo cURL:**
```bash
curl -X GET http://localhost:8080/auth/health
```

**Respuesta (200 OK):**
```json
{
  "status": "UP",
  "timestamp": "2026-08-19T22:15:30.123456Z"
}
```

---

#### 2. Registro de Usuario (Sign Up)
Registra un nuevo usuario en la base de datos (la contraseña se encripta con BCrypt).

- **Método:** `POST`
- **Ruta:** `/auth/sign-up`
- **Headers:** `Content-Type: application/json`

**Cuerpo de la Petición:**
```json
{
  "name": "Juan Perez",
  "email": "juan.perez@example.com",
  "password": "miPasswordSeguro123"
}
```

**Ejemplo cURL:**
```bash
curl -X POST http://localhost:8080/auth/sign-up \
  -H "Content-Type: application/json" \
  -d "{\"name\":\"Juan Perez\",\"email\":\"juan.perez@example.com\",\"password\":\"miPasswordSeguro123\"}"
```

**Respuesta (200 OK):**
```json
{
  "id": 1,
  "name": "Juan Perez",
  "email": "juan.perez@example.com"
}
```

---

#### 3. Inicio de Sesión (Sign In)
Autentica al usuario y retorna un token JWT válido.

- **Método:** `POST`
- **Ruta:** `/auth/sign-in`
- **Headers:** `Content-Type: application/json`

**Cuerpo de la Petición:**
```json
{
  "email": "juan.perez@example.com",
  "password": "miPasswordSeguro123"
}
```

**Ejemplo cURL:**
```bash
curl -X POST http://localhost:8080/auth/sign-in \
  -H "Content-Type: application/json" \
  -d "{\"email\":\"juan.perez@example.com\",\"password\":\"miPasswordSeguro123\"}"
```

**Respuesta (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJqdWFuLnBlcmV6QGV4YW1wbGUuY29tIiwiaWF0IjoxNzU1NjM5MDAwLCJleHAiOjE3NTU3MjU0MDB9..."
}
```

---

### 🔒 Endpoints Protegidos (Gestión de Tareas)

> ⚠️ **Importante:** Todos los endpoints bajo `/api/tasks/**` requieren enviar el encabezado `Authorization: Bearer <TOKEN_JWT>` obtenido en el inicio de sesión.

---

#### 4. Listar todas las tareas
- **Método:** `GET`
- **Ruta:** `/api/tasks`
- **Headers:**
  - `Authorization: Bearer <TOKEN_JWT>`

**Ejemplo cURL:**
```bash
curl -X GET http://localhost:8080/api/tasks \
  -H "Authorization: Bearer <TOKEN_JWT>"
```

**Respuesta (200 OK):**
```json
[
  {
    "id": 1,
    "title": "Aprender Spring Boot",
    "description": "Completar el curso de Spring Boot y seguridad JWT"
  },
  {
    "id": 2,
    "title": "Configurar MySQL",
    "description": "Crear base de datos y esquemas necesarios"
  }
]
```

---

#### 5. Obtener una tarea por ID
- **Método:** `GET`
- **Ruta:** `/api/tasks/{id}`
- **Headers:**
  - `Authorization: Bearer <TOKEN_JWT>`

**Ejemplo cURL:**
```bash
curl -X GET http://localhost:8080/api/tasks/1 \
  -H "Authorization: Bearer <TOKEN_JWT>"
```

**Respuesta (200 OK):**
```json
{
  "id": 1,
  "title": "Aprender Spring Boot",
  "description": "Completar el curso de Spring Boot y seguridad JWT"
}
```

**Respuesta si no existe (404 Not Found):**
```json
{
  "message": "Task not found with id: 99"
}
```

---

#### 6. Crear una nueva tarea
- **Método:** `POST`
- **Ruta:** `/api/tasks`
- **Headers:**
  - `Content-Type: application/json`
  - `Authorization: Bearer <TOKEN_JWT>`

**Cuerpo de la Petición:**
```json
{
  "title": "Hacer la compra",
  "description": "Comprar leche, café, frutas y pan"
}
```

**Ejemplo cURL:**
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <TOKEN_JWT>" \
  -d "{\"title\":\"Hacer la compra\",\"description\":\"Comprar leche, café, frutas y pan\"}"
```

**Respuesta (201 Created):**
```json
{
  "id": 3,
  "title": "Hacer la compra",
  "description": "Comprar leche, café, frutas y pan"
}
```

---

#### 7. Actualizar una tarea existente
- **Método:** `PUT`
- **Ruta:** `/api/tasks/{id}`
- **Headers:**
  - `Content-Type: application/json`
  - `Authorization: Bearer <TOKEN_JWT>`

**Cuerpo de la Petición:**
```json
{
  "title": "Hacer la compra (Actualizado)",
  "description": "Comprar leche, café, frutas, pan y zumo de naranja"
}
```

**Ejemplo cURL:**
```bash
curl -X PUT http://localhost:8080/api/tasks/3 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <TOKEN_JWT>" \
  -d "{\"title\":\"Hacer la compra (Actualizado)\",\"description\":\"Comprar leche, café, frutas, pan y zumo de naranja\"}"
```

**Respuesta (200 OK):**
```json
{
  "id": 3,
  "title": "Hacer la compra (Actualizado)",
  "description": "Comprar leche, café, frutas, pan y zumo de naranja"
}
```

---

#### 8. Eliminar una tarea
- **Método:** `DELETE`
- **Ruta:** `/api/tasks/{id}`
- **Headers:**
  - `Authorization: Bearer <TOKEN_JWT>`

**Ejemplo cURL:**
```bash
curl -X DELETE http://localhost:8080/api/tasks/3 \
  -H "Authorization: Bearer <TOKEN_JWT>"
```

**Respuesta (204 No Content):**
*(Cuerpo vacío)*

---

## 🔒 Manejo de Errores y Seguridad

- **401 Unauthorized:** Si intentas acceder a cualquier ruta `/api/tasks/**` sin enviar el token o con un token inválido/expirado.
- **404 Not Found:** Cuando se solicita o intenta modificar/eliminar una tarea cuyo ID no existe en la base de datos.
- **400 Bad Request:** Si las validaciones de campos requeridos o formatos no se cumplen.
