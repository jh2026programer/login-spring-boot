# Login con Spring Boot

## Descripción
Sistema de autenticación completo desarrollado con Spring Boot, Spring Security y Thymeleaf.

## Tecnologías utilizadas
- Spring Boot 3.2.0
- Spring Security 6.x
- Spring Data JPA
- Thymeleaf
- MySQL
- Bootstrap 5

## Requisitos previos
- Java 17
- MySQL (XAMPP)
- Maven

## Configuración de la base de datos
1. Crear base de datos llamada `db_login`
2. Importar el archivo SQL (incluido en el repositorio)
3. Usuario: `root`, contraseña: (vacío)

## Cómo ejecutar el proyecto
1. Clonar el repositorio
2. Abrir en Spring Tool Suite
3. Ejecutar `LoginApplication.java`
4. Acceder a `http://localhost:8080`

## Credenciales de prueba
| Usuario | Contraseña | Rol |
|---------|-----------|-----|
| admin   | (registrarse) | ADMIN |
| usuario | (registrarse) | USER |

## Estructura del proyecto
login/
├── config/ → Configuración de Spring Security
├── controller/ → Controladores MVC
├── model/ → Entidades (Usuario, Rol)
├── repository/ → Repositorios JPA
├── service/ → Lógica de negocio
├── resources/
│ ├── templates/ → Vistas Thymeleaf
│ └── application.properties

## Autores
Jhon Emerson Blanco Pineda
Yarin Jaziel Angulo Angulo
Duban Felipe Guarin Aroca
