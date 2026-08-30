ATM Hub System
===============

Propósito
---------
Sistema de cajeros automáticos con procesamiento de transacciones financieras.
Demuestra capacidades de procesamiento en tiempo real, autorización de
transacciones y gestión de tarjetas en entorno bancario.

Stack principal
---------------
- Java 17, Spring Boot 3.2.2
- Oracle 19c o PostgreSQL 15
- Seguridad SSL/TLS para transacciones
- Validación de tarjetas en tiempo real

Tipo de transacciones
--------------------
1. RETIRO: Retiro de efectivo
2. CONSULTA: Consulta de saldo
3. TRANSFERENCIA: Transferencia entre cuentas
4. PAGO: Pago de servicios

Endpoints REST
--------------
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | /api/transacciones | Crear nueva transacción |
| GET | /api/transacciones/tarjeta/{tarjeta} | Por número de tarjeta |
| GET | /api/transacciones/tipo/{tipo} | Por tipo de transacción |
| PUT | /api/transacciones/{id}/autorizar | Autorizar transacción |

Seguridad
---------
- Validación de tarjeta en tiempo real
- Tiempo de respuesta objetivo: < 200ms
- Logging de todas las transacciones
- Auditoría de autorizaciones

Despliegue
----------
```bash
./mvnw spring-boot:run -Dspring.profiles.active=local
```

Licencia
--------
MIT License - Datos ficticios para portafolio de empleo.
