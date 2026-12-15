# Vault Pay

API backend en Java 21 y Spring Boot para gestión de billeteras digitales y transferencias de dinero sobre PostgreSQL. El proyecto está en construcción (enfoque de portafolio), así que varias partes todavía están en proceso o sujetas a ajustes mientras avanzo con el MVP.

## Qué busca hacer (y qué problemas importa resolver)
En sistemas de pagos o billeteras, los reintentos por fallos de red o las peticiones concurrentes suelen dar dolores de cabeza:
* Cobros duplicados si el cliente reintenta tras un timeout.
* Saldos inconsistentes o condiciones de carrera cuando dos movimientos tocan la misma cuenta.
* Poca trazabilidad si solo se actualiza un número de saldo sin guardar el historial de movimientos.

## Stack actual
* **Java 21** + **Spring Boot** (Web MVC, Spring Data JPA)
* **PostgreSQL**
* **Lombok** y **Maven**

## Estado del avance
* Esquema de base de datos definido con tablas para `usuario`, `cuenta`, `transferencia`, `cuentaorigen` y `cuentadestino` (usando `NUMERIC(20, 2)` para montos y `idempotency_key` único en transferencias).
* Entidades JPA, DTOs, repositorios, servicio y controlador de usuario creados y probando conexión/arranque.
* Pendiente por refinar y completar: lógica completa de depósitos y transferencias transaccionales, manejo de idempotencia en el flujo de pago, validaciones de entrada y encriptación real de contraseñas (hoy se guardan directo para avanzar rápido en pruebas).

## Cómo correrlo en local
1. Crea la base de datos en PostgreSQL (por ejemplo `vaultpay` o la que pongas en tu `application.properties`).
2. Ajusta `spring.datasource.url`, `spring.datasource.username` y `spring.datasource.password` en `src/main/resources/application.properties`.
3. Ejecuta `PlayApplication` desde el IDE o con Maven:

```bash
./mvnw spring-boot:run
