# Esports Platform

## Descripción del proyecto

Esports Platform es un proyecto backend desarrollado con arquitectura de microservicios para la asignatura Desarrollo FullStack 1.

El sistema permite gestionar información relacionada con socios y planes de una plataforma E-Sports, utilizando servicios separados, comunicación REST entre microservicios y un API Gateway como punto de entrada centralizado.

## Integrantes

- Johan Castro
- Fabricio Arroyo

## Microservicios implementados

### esports-core-api

Microservicio principal encargado de gestionar los datos de socios y planes.

Funciones principales:

- Listar socios.
- Listar planes.
- Contar socios registrados.
- Contar planes registrados.
- Verificar estado del servicio.

### esports-auth-api

Microservicio encargado de autenticación básica y consumo de información desde Core API mediante Feign Client.

Funciones principales:

- Login de usuario.
- Obtener socios desde Core API.
- Obtener planes desde Core API.
- Mostrar mensaje de bienvenida.
- Mostrar versión de la API.

### esports-gateway-service

API Gateway encargado de centralizar las rutas hacia los microservicios del sistema.

Permite acceder a los servicios Auth API y Core API desde un punto de entrada común.

## Arquitectura utilizada

El proyecto aplica el patrón CSR:

- Controller: recibe y expone las solicitudes REST.
- Service: contiene la lógica de negocio.
- Repository: gestiona el acceso a datos mediante JPA.
- Entity/Model: representa las entidades del dominio.
- DTO: permite transportar datos entre capas y microservicios.
- Client: permite la comunicación entre microservicios mediante Feign.

## Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Feign Client
- Spring Cloud Gateway
- Swagger / OpenAPI
- JUnit
- Mockito
- Maven
- GitHub

## Puertos locales

| Servicio | Puerto |
|---|---|
| esports-auth-api | 8080 |
| esports-core-api | 8081 |
| esports-gateway-service | 8084 |

## Endpoints principales

### Core API

```text
GET /api/socios
GET /api/planes
GET /api/estado
GET /api/socios/count
GET /api/planes/count