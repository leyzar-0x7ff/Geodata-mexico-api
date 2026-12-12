# API de Geodatos de México

API REST ligera y portátil para consultar los estados y municipios de México, basada en los catálogos oficiales del INEGI.

Los datos viven en una base SQLite de solo lectura incluida en el propio JAR, por lo que no necesita un servidor de base de datos externo.

## Tecnologías

- Java 21
- Spring Boot 4.2.0 (Web MVC, JDBC, Validation, Cache)
- SQLite (`sqlite-jdbc`) en modo solo lectura
- Caffeine como caché en memoria
- springdoc-openapi (Swagger UI)
- Maven (wrapper incluido)

## Requisitos

- JDK 21 o superior
- Docker (opcional, solo para ejecutar con contenedor)

No necesitas instalar Maven: el proyecto incluye `mvnw`.

## Ejecutar

```bash
./mvnw spring-boot:run
```

La aplicación queda disponible en `http://localhost:8080`.

### Con Docker

```bash
docker build -t geodata-mexico-api .
docker run -p 8080:8080 geodata-mexico-api
```

La imagen usa un JRE reducido con `jlink` y se ejecuta con un usuario sin privilegios.

## Documentación interactiva

Swagger UI, con la documentación en español y la opción de probar cada endpoint:

```
http://localhost:8080/swagger-ui.html
```

## Endpoints

Todas las rutas parten de `/api/v1` y solo aceptan `GET`.

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/states` | Lista los 32 estados. Con `busqueda`, filtra por nombre o abreviatura |
| GET | `/states/{claveEstado}` | Obtiene un estado por su clave INEGI (1 o 2 dígitos) |
| GET | `/states/{claveEstado}/municipalities` | Lista los municipios de un estado |
| GET | `/municipalities/{claveMunicipio}` | Obtiene un municipio por su clave geoestadística de 5 dígitos |
| GET | `/municipalities` | Busca municipios o cabeceras municipales |

### Parámetros

| Parámetro | Dónde | Descripción |
|---|---|---|
| `busqueda` | query | Texto a buscar. En `/municipalities` es obligatorio (de 2 a 80 caracteres). No distingue acentos ni mayúsculas |
| `claveEstado` | ruta o query | Clave INEGI del estado, por ejemplo `30` (Veracruz). En `/municipalities` filtra la búsqueda y es opcional |
| `claveMunicipio` | ruta | Clave geoestadística de 5 dígitos: 2 del estado y 3 del municipio, por ejemplo `30118` |

La búsqueda de municipios devuelve un máximo de 50 resultados.

### Ejemplos

```bash
# Todos los estados
curl http://localhost:8080/api/v1/states

# Buscar estados
curl "http://localhost:8080/api/v1/states?busqueda=veracruz"

# Un estado por su clave
curl http://localhost:8080/api/v1/states/30

# Municipios de un estado
curl http://localhost:8080/api/v1/states/30/municipalities

# Un municipio por su clave
curl http://localhost:8080/api/v1/municipalities/30118

# Buscar municipios, limitando a un estado
curl "http://localhost:8080/api/v1/municipalities?busqueda=villahermosa&claveEstado=27"
```

### Respuestas

Estado:

```json
{
  "code": "30",
  "name": "Veracruz de Ignacio de la Llave",
  "abbreviation": "Ver."
}
```

Municipio:

```json
{
  "geoCode": "30118",
  "stateCode": "30",
  "municipalityCode": "118",
  "name": "Orizaba",
  "seat": "Orizaba"
}
```

Los errores se devuelven en formato `ProblemDetail`: `404` si el recurso no existe y `400` si un parámetro no es válido.

## Configuración

Los valores principales están en `src/main/resources/application.properties`:

- Puerto: `8080`
- Caché Caffeine: hasta 3000 entradas, con expiración a las 24 horas
- Compresión GZIP para respuestas JSON de más de 1 KB
- CORS abierto para `/api/**` (solo `GET` y `OPTIONS`)

## Estructura

```
src/main/java/io/github/geodata_mexico_api/
├── config/          Configuración de CORS y de OpenAPI
├── state/           Controlador, servicio, repositorio y DTO de estados
├── municipality/    Controlador, servicio, repositorio y DTO de municipios
└── shared/          Normalizador de texto y manejo de errores
src/main/resources/db/mexico.db    Base SQLite con los catálogos
```

## Pruebas

```bash
./mvnw test
```

## Licencia

MIT
