# Foro Hub API — Challenge Alura Latam

API REST construida con Spring Boot 3 para el challenge **Foro Hub** de Alura Latam.

---

## Tecnologías

| Tecnología | Versión |
|---|---|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Spring Security | 6.x |
| Spring Data JPA | 3.x |
| MySQL | 8.x |
| Flyway | 9.x |
| JWT (Auth0) | 4.4.0 |
| Springdoc OpenAPI | 2.3.0 |
| Lombok | - |

---

## Configuración

### 1. Base de datos

Crear la base de datos MySQL:
```sql
CREATE DATABASE forohub;
```

### 2. application.properties

Editar `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forohub
spring.datasource.username=root
spring.datasource.password=TU_PASSWORD
```

### 3. Variable de entorno (opcional)
```bash
export JWT_SECRET=tu_secreto_super_seguro_de_32_caracteres
```

### 4. Ejecutar
```bash
mvn spring-boot:run
```

Flyway aplicará automáticamente las migraciones y creará las tablas + datos de prueba.

---

## Endpoints

### Autenticación

| Método | URL | Descripción |
|--------|-----|-------------|
| POST | `/login` | Obtener token JWT |

**Body:**
```json
{
  "email": "admin@forohub.com",
  "contrasena": "Admin1234"
}
```

---

### Tópicos (requieren Bearer Token)

| Método | URL | Descripción |
|--------|-----|-------------|
| POST | `/topicos` | Crear tópico |
| GET | `/topicos` | Listar tópicos (paginado, ordenado por fecha ASC) |
| GET | `/topicos?curso=Spring Boot 3&anio=2024` | Filtrar por curso y año |
| GET | `/topicos/{id}` | Detalle de un tópico |
| PUT | `/topicos/{id}` | Actualizar tópico |
| DELETE | `/topicos/{id}` | Eliminar tópico |

**Body POST/PUT:**
```json
{
  "titulo": "Mi primera pregunta",
  "mensaje": "¿Cómo configuro Flyway?",
  "autorId": 1,
  "cursoId": 1
}
```

---

## Documentación Swagger

Una vez corriendo la aplicación, accede a:

```
http://localhost:8080/swagger-ui.html
```

1. Ejecuta `POST /login` para obtener el token
2. Haz clic en **Authorize 🔒** e ingresa: `Bearer <tu_token>`
3. ¡Ya puedes probar todos los endpoints!

---

## Diagrama de Base de Datos

```
usuarios
├── id (PK)
├── nombre
├── email (UNIQUE)
└── contrasena

cursos
├── id (PK)
├── nombre
└── categoria

topicos
├── id (PK)
├── titulo
├── mensaje
├── fecha_creacion
├── status (ABIERTO | CERRADO | NO_RESPONDIDO | RESUELTO)
├── autor_id (FK → usuarios)
└── curso_id (FK → cursos)

respuestas
├── id (PK)
├── mensaje
├── topico_id (FK → topicos)
├── fecha_creacion
├── autor_id (FK → usuarios)
└── solucion (boolean)
```

---

## ✅ Reglas de negocio implementadas

- ✅ Todos los campos de tópico son obligatorios (@Valid + @NotBlank)
- ✅ No se permiten tópicos duplicados (mismo título + mensaje)
- ✅ Solo usuarios autenticados pueden operar la API (JWT)
- ✅ Paginación con @PageableDefault (10 por página, ASC por fecha)
- ✅ Filtrado opcional por curso y año
- ✅ Manejo de errores con @RestControllerAdvice

---

## Pruebas con Insomnia/Postman

1. `POST http://localhost:8080/login` → copiar el token
2. Agregar header: `Authorization: Bearer <token>`
3. Probar los demás endpoints

---

*Challenge realizado como parte del programa Oracle Next Education + Alura Latam*
