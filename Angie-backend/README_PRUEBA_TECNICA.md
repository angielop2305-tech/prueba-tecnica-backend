# Prueba Técnica - Backend Spring Boot

## Descripción
Implementación de una API REST que procesa usuarios y filtra edades impares según reglas de negocio específicas.

## Requisitos Implementados

### 1. Clase ProcesadorPersonas
- Recorre un HashMap<String, Integer> con nombres y edades
- Valida que la lista no sea null o vacía (lanza Exception)
- Valida que no haya números negativos (lanza Exception con el número inválido)
- Retorna solo nombres y edades con números impares
- Ignora números pares

### 2. Endpoints REST
- GET /usuarios - Obtiene listado de personas con edades impares
- GET /usuarios/edad-maxima - Obtiene la edad máxima
- POST /usuarios - Crea un nuevo usuario

## Estructura del Proyecto

```
src/main/java/com/angie/backend/
├── controller/
│   └── UsuarioController.java
├── service/
│   └── UsuarioService.java
├── ejercicio/
│   └── ProcesadorPersonas.java
├── dto/
│   └── UsuarioDto.java
└── exception/
    └── GlobalExceptionHandler.java
```

## Tecnologías
- Java 17
- Spring Boot 4.0.3
- Spring Web MVC
- Jakarta Bean Validation
- Swagger/OpenAPI 3.0.1
- Maven

## Ejecución
```bash
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## Documentación API

Swagger UI: `http://localhost:8080/swagger-ui.html`

## Endpoints

### GET /usuarios
Obtiene el listado de personas con edades impares.

**Response (200 OK):**
```json
{
  "Ana": 25,
  "Juan": 17,
  "Sofía": 29
}
```

### GET /usuarios/edad-maxima
Obtiene la edad máxima del listado.

**Response (200 OK):**
```json
29
```

### POST /usuarios
Crea un nuevo usuario y retorna el listado actualizado con edades impares.

**Request:**
```json
{
  "nombre": "Roberto",
  "edad": 35
}
```

**Response (200 OK):**
```json
{
  "Ana": 25,
  "Juan": 17,
  "Sofía": 29,
  "Roberto": 35
}
```

**Response (400 Bad Request):**
```json
{
  "nombre": "El nombre no puede estar vacío"
}
```

## Validaciones

- Nombre no puede estar vacío
- Edad debe ser mayor que 0
- Solo se retornan personas con edades impares
- Números negativos lanzan excepción

## Características

- Separación de responsabilidades (Controller → Service → Component)
- Validaciones con Bean Validation
- Manejo centralizado de excepciones
- Inyección de dependencias
- CORS configurado para localhost:4200
- Datos en memoria (HashMap)
