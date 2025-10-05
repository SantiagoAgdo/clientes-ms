# Microservicio Cliente-Persona

## Requisitos Previos

- Java 17
- Maven 3.6+
- PostgreSQL 12+

## Configuración de Base de Datos

1. Instalar PostgreSQL
2. usar el script

## Instalación y Ejecución

### Opción 1: Con Docker (Recomendado)

1. Clonar el repositorio
2. Navegar al directorio del proyecto
3. Ejecutar con Docker Compose:
```bash
docker-compose up --build
```

### Opción 2: Desde imagen exportada

1. Cargar la imagen Docker:
```bash
docker load -i devsu-cliente-service.tar
```

2. Ejecutar PostgreSQL:
```bash
docker run -d --name postgres-devsu \
  -e POSTGRES_DB=cuentas_db \
  -e POSTGRES_USER=user \
  -e POSTGRES_PASSWORD=devsu \
  -p 5432:5432 \
  postgres:15-alpine
```

3. Ejecutar la aplicación:
```bash
docker run -d --name cliente-service \
  --link postgres-devsu \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://postgres-devsu:5432/cuentas_db \
  -e SPRING_DATASOURCE_USERNAME=user \
  -e SPRING_DATASOURCE_PASSWORD=devsu \
  -p 8080:8080 \
  devsu-cliente-service:latest
```

### Opción 3: Manual con Maven

1. Instalar PostgreSQL y crear base de datos
2. Ejecutar:
```bash
mvn clean install
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## API Endpoints

### Crear Cliente
```bash
curl -X POST http://localhost:8080/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Jose Lema",
    "direccion": "Otavalo sn y principal",
    "telefono": "0982547851",
    "contrasena": "1234",
    "estado": true
  }'
```

### Listar Todos los Clientes
```bash
curl -X GET http://localhost:8080/clientes
```

### Obtener Cliente por ID
```bash
curl -X GET http://localhost:8080/clientes/1
```

### Actualizar Cliente
```bash
curl -X PUT http://localhost:8080/clientes/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Jose Lema Actualizado",
    "direccion": "Nueva direccion 123",
    "telefono": "0987654321",
    "contrasena": "newpass",
    "estado": true
  }'
```

### Eliminar Cliente
```bash
curl -X DELETE http://localhost:8080/clientes/1
```

## Datos de Prueba

### Cliente 1
```bash
curl -X POST http://localhost:8080/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Jose Lema",
    "direccion": "Otavalo sn y principal",
    "telefono": "0982547851",
    "contrasena": "1234",
    "estado": true
  }'
```

### Cliente 2
```bash
curl -X POST http://localhost:8080/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Marianela Montalvo",
    "direccion": "Amazonas y NNUU",
    "telefono": "0975489655",
    "contrasena": "5678",
    "estado": true
  }'
```

### Cliente 3
```bash
curl -X POST http://localhost:8080/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Juan Osorio",
    "direccion": "13 junio y Equinoccial",
    "telefono": "0988745871",
    "contrasena": "1245",
    "estado": true
  }'
```


## Tecnologías Utilizadas

- Spring Boot 3.5.6
- Spring Data JPA
- PostgreSQL
- ModelMapper
- Lombok
- JUnit 5
- Mockito

