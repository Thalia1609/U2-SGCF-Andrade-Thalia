# SGCF — Gestión de Clientes (Spring Boot, arquitectura por capas)

**Asignatura:** Bases de la Programación Web (BPW001) — Unidad 2, SGCF
**Universidad:** Universidad Técnica Estatal de Quevedo (UTEQ)
**Estudiante:** Thalia Mercedes Andrade Loor
**Recurso asignado:** Clientes (`/api/clientes`)

## 1. Descripción

Aplicación backend para gestionar el recurso **Clientes** de un Sistema de Gestión Comercial y de Facturación (SGCF). Aplica arquitectura por capas (`model`, `dto`, `service`, `controller`, `config`, `exception`), inyección de dependencias por constructor, manejo centralizado de excepciones, un **filtro** y un **interceptor**, y una **vista administrativa con Thymeleaf**.

Según el alcance de la práctica, **no se usa base de datos real, JPA ni repositorios**: los datos se almacenan temporalmente en una colección Java (`LinkedHashMap`) dentro de la capa de servicio y se pierden al detener la aplicación.

## 2. Requisitos y dependencias

| Herramienta | Versión |
|---|---|
| JDK | 21 (o superior LTS) |
| Spring Boot | 4.1.3 |
| Maven | incluido con Maven Wrapper (`mvnw`) |
| Postman | para ejecutar la colección |

Dependencias Maven: `spring-boot-starter-webmvc` (Spring Web), `spring-boot-starter-thymeleaf`, `spring-boot-starter-validation` y `spring-boot-starter-test` (pruebas).

## 3. Instalación

```bash
git clone https://github.com/Thalia1609/U2-SGCF-Andrade-Thalia.git
cd U2-SGCF-Andrade-Thalia
```

Se necesita conexión a internet la primera vez para descargar las dependencias.

## 4. Ejecución

```bash
# Windows PowerShell
.\mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

También puede ejecutarse la clase `SgcfApplication` desde IntelliJ IDEA.

- API REST: `http://localhost:8080/api/clientes`
- Vista administrativa (Thymeleaf): `http://localhost:8080/clientes`

Si el puerto 8080 está ocupado, cambie `server.port` en `application.properties` y la variable `baseUrl` en Postman. Al iniciar se cargan 5 clientes ficticios (`app.datos-iniciales=true`).

## 5. Estructura del proyecto

```
src/main/java/com/uteq/sgcf/
├── SgcfApplication.java
├── model/        Cliente.java
├── dto/          ClienteRequest.java, ClienteResponse.java
├── service/      ClienteService.java, ClienteServiceImpl.java
├── controller/   ClienteRestController.java, ClienteWebController.java
├── config/       AuditoriaFilter.java, TiempoInterceptor.java, WebConfig.java, CargadorDatos.java
└── exception/    GlobalExceptionHandler.java, ApiError.java y excepciones propias
src/main/resources/
├── application.properties
└── templates/clientes.html
postman/U2_SGCF_Andrade_Thalia.postman_collection.json
```

## 6. Modelo `Cliente`

| Atributo | Tipo | Descripción |
|---|---|---|
| `id` | `Long` | Identificador único autogenerado |
| `identificacion` | `String` | Cédula (10 dígitos) o RUC (13 dígitos); **única** |
| `tipoCliente` | `String` | `NATURAL` o `EMPRESA` |
| `nombre` | `String` | Nombre completo o razón social |
| `correo` | `String` | Correo electrónico; **único** |
| `telefono` | `String` | 7 a 10 dígitos |
| `direccion` | `String` | Dirección |
| `ciudad` | `String` | Ciudad |
| `limiteCredito` | `BigDecimal` | Mayor o igual a 0 |
| `fechaRegistro` | `LocalDate` | Asignada automáticamente |
| `activo` | `boolean` | Estado del cliente |

### Reglas de negocio

1. **Sin duplicados:** la identificación y el correo no pueden repetirse → `409`.
2. **Coherencia tipo/identificación:** un cliente `NATURAL` usa cédula de 10 dígitos y una `EMPRESA` usa RUC de 13 dígitos → `400`.
3. **Límite de crédito:** un cliente `NATURAL` no puede superar 5000.00 → `400`.

## 7. Endpoints

| Método | Endpoint | Funcionalidad | Éxito |
|---|---|---|---|
| GET | `/api/clientes` | Consultar todos los registros | 200 |
| GET | `/api/clientes/{id}` | Consultar un registro | 200 |
| POST | `/api/clientes` | Registrar un cliente | 201 |
| PUT | `/api/clientes/{id}` | Actualizar un cliente | 200 |
| DELETE | `/api/clientes/{id}` | Eliminar un cliente | 204 |
| GET | `/clientes` | Vista HTML con Thymeleaf | 200 |

| Código | Cuándo ocurre |
|---|---|
| `400` | Datos inválidos, JSON mal formado o incumplimiento de las reglas 2 y 3 |
| `404` | El cliente no existe |
| `409` | Identificación o correo duplicados |

Ejemplo de `POST /api/clientes`:

```json
{
  "identificacion": "1700000010",
  "tipoCliente": "NATURAL",
  "nombre": "María Fernanda Loor",
  "correo": "maria.loor@example.com",
  "telefono": "0996666666",
  "direccion": "Av. Pichincha 456",
  "ciudad": "Quevedo",
  "limiteCredito": 1500.00
}
```

## 8. Filtro e interceptor

- **`AuditoriaFilter`** (nivel Servlet): registra en consola el método HTTP y la URL de cada solicitud, incluso de rutas inexistentes.
- **`TiempoInterceptor`** (nivel Spring MVC): mide el tiempo de procesamiento entre `preHandle` y `afterCompletion`; está registrado en `WebConfig` para `/api/**` y `/clientes`.

Ejemplo de salida en consola:

```
[FILTRO] ENTRADA  GET /api/clientes
[INTERCEPTOR] GET /api/clientes procesada en 2.31 ms (HTTP 200)
[FILTRO] SALIDA   GET /api/clientes -> HTTP 200
```

## 9. Pruebas

- **Postman:** importar `postman/U2_SGCF_Andrade_Thalia.postman_collection.json` y ejecutarla en orden con el *Collection Runner* (16 pruebas con verificaciones automáticas: 200, 201, 204, 400, 404 y 409). La variable `clienteId` se guarda sola al crear el primer cliente.
- **Unitarias:** `./mvnw test` ejecuta las pruebas de la lógica de negocio.

## 10. Uso de IA

Se utilizó inteligencia artificial como apoyo en la programación y documentación; el código fue revisado y es comprendido por la estudiante.
