# Servicio REST de Gestión de Empleados

Este proyecto implementa un servicio REST en Java utilizando Spring Boot que permite registrar empleados con validaciones completas y almacenamiento en base de datos MySQL a través de servicios SOAP.

## Características

- **Servicio REST GET** para recibir datos del empleado
- **Validaciones completas**:
  - Campos obligatorios no vacíos
  - Formato de fechas válido (yyyy-MM-dd)
  - Empleado mayor de edad (18+ años)
  - Salario mayor a 0
  - Fechas lógicas (no posteriores a la fecha actual)
- **Cálculos automáticos**:
  - Edad actual del empleado (años, meses, días)
  - Tiempo de vinculación a la compañía (años, meses, días)
- **Integración SOAP** para almacenamiento en base de datos MySQL
- **Respuesta JSON** con toda la información del empleado y cálculos

## Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/empleado/
│   │   ├── EmpleadoServiceApplication.java    # Clase principal
│   │   ├── model/
│   │   │   └── Empleado.java                  # Entidad JPA
│   │   ├── dto/
│   │   │   └── EmpleadoResponse.java          # DTO de respuesta
│   │   ├── repository/
│   │   │   └── EmpleadoRepository.java        # Repositorio JPA
│   │   ├── service/
│   │   │   ├── ValidacionService.java         # Servicio de validación
│   │   │   ├── CalculoService.java            # Servicio de cálculos
│   │   │   └── SoapIntegrationService.java    # Integración SOAP
│   │   ├── soap/
│   │   │   └── EmpleadoSoapService.java       # Servicio SOAP
│   │   ├── controller/
│   │   │   └── EmpleadoController.java        # Controlador REST
│   │   └── config/
│   │       └── SoapConfig.java                # Configuración SOAP
│   └── resources/
│       └── application.properties             # Configuración
└── pom.xml                                    # Dependencias Maven
```

## Requisitos

- Java 17+
- Maven 3.6+
- MySQL 8.0+
- Spring Boot 3.1.5

## Configuración de Base de Datos

Crear una base de datos MySQL con los siguientes parámetros:

```sql
CREATE DATABASE empleados_db;
```

Configurar en `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/empleados_db
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password
```

## Ejecución

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar la aplicación
mvn spring-boot:run
```

La aplicación estará disponible en:
- **REST API**: http://localhost:8080/api/empleados
- **SOAP Service**: http://localhost:8080/soap/EmpleadoService
- **Health Check**: http://localhost:8080/api/empleados/health

## API Endpoints

### Registrar Empleado (GET)

**URL**: `/api/empleados/registrar`

**Parámetros de consulta**:
- `nombres` (String, obligatorio)
- `apellidos` (String, obligatorio)
- `tipoDocumento` (String, obligatorio)
- `numeroDocumento` (String, obligatorio, único)
- `fechaNacimiento` (Date, formato yyyy-MM-dd, obligatorio)
- `fechaVinculacion` (Date, formato yyyy-MM-dd, obligatorio)
- `cargo` (String, obligatorio)
- `salario` (Double, obligatorio, > 0)

**Ejemplo de request**:
```bash
curl "http://localhost:8080/api/empleados/registrar?nombres=Juan&apellidos=Pérez&tipoDocumento=CC&numeroDocumento=12345678&fechaNacimiento=1990-05-15&fechaVinculacion=2020-01-15&cargo=Desarrollador&salario=5000000"
```

**Respuesta exitosa** (200 OK):
```json
{
  "success": true,
  "message": "Empleado procesado exitosamente",
  "empleado": {
    "nombres": "Juan",
    "apellidos": "Pérez",
    "tipoDocumento": "CC",
    "numeroDocumento": "12345678",
    "fechaNacimiento": "1990-05-15",
    "fechaVinculacion": "2020-01-15",
    "cargo": "Desarrollador",
    "salario": 5000000.0,
    "edad": {
      "años": 34,
      "meses": 7,
      "dias": 3
    },
    "tiempoVinculacion": {
      "años": 4,
      "meses": 11,
      "dias": 3
    }
  },
  "soapResult": "SUCCESS: Empleado guardado exitosamente con ID: 1"
}
```

**Respuesta de error** (400 Bad Request):
```json
{
  "success": false,
  "message": "Error de validación",
  "errors": [
    "Los nombres son obligatorios",
    "El empleado debe ser mayor de edad (18 años o más)"
  ]
}
```

### Health Check (**: `//health`

**Respuesta**api/empleadosGET)

**URL:
```json
{
  "status": "UP",
  "message": "Servicio de empleados funcionando correctamente"
}
```

## Servicios SOAP Disponibles

### guardarEmpleado
Guarda un empleado en la base de datos.

### buscarEmpleado
Busca un empleado por número de documento.

### eliminarEmpleado
Elimina un empleado por número de documento.

## Validaciones Implementadas

1. **Campos obligatorios**: Todos los campos deben estar presentes y no vacíos
2. **Formato de fechas**: Las fechas deben estar en formato yyyy-MM-dd
3. **Mayor de edad**: El empleado debe tener 18 años o más
4. **Salario válido**: El salario debe ser mayor a 0
5. **Fechas lógicas**: Las fechas no pueden ser posteriores a la fecha actual
6. **Documento único**: El número de documento debe ser único en la base de datos

## Cálculos Automáticos

### Edad Actual
Se calcula desde la fecha de nacimiento hasta la fecha actual, retornando:
- Años completos
- Meses adicionales
- Días adicionales

### Tiempo de Vinculación
Se calcula desde la fecha de vinculación hasta la fecha actual, retornando:
- Años completos
- Meses adicionales
- Días adicionales

## Tecnologías Utilizadas

- **Spring Boot 3.1.5**
- **Spring Data JPA**
- **Spring Web Services (SOAP)**
- **MySQL 8.0**
- **Hibernate**
- **Jackson** (JSON)
- **Apache CXF** (SOAP)
- **Maven**

## Estructura de Base de Datos

La tabla `empleados` se crea automáticamente con la siguiente estructura:

```sql
CREATE TABLE empleados (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    tipo_documento VARCHAR(50) NOT NULL,
    numero_documento VARCHAR(50) NOT NULL UNIQUE,
    fecha_nacimiento DATE NOT NULL,
    fecha_vinculacion DATE NOT NULL,
    cargo VARCHAR(100) NOT NULL,
    salario DOUBLE NOT NULL
);
```

## Manejo de Errores

El servicio maneja los siguientes tipos de errores:
- **400 Bad Request**: Errores de validación
- **500 Internal Server Error**: Errores internos del servidor

Todos los errores incluyen mensajes descriptivos para facilitar la depuración.