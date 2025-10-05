-- Script de inicialización de base de datos
-- Este script se ejecuta automáticamente cuando se crea el contenedor de PostgreSQL

-- Crear base de datos si no existe
SELECT 'CREATE DATABASE cuentas_db'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'cuentas_db')\gexec

-- Conectar a la base de datos cuentas_db
\c cuentas_db;

-- Crear extensiones útiles
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Las tablas se crearán automáticamente por JPA/Hibernate
-- cuando la aplicación Spring Boot se conecte

-- Datos de prueba opcionales (se pueden insertar después)
-- INSERT INTO persona (nombre, genero, edad, identificacion, direccion, telefono) 
-- VALUES ('Jose Lema', 'M', 30, '12345678', 'Otavalo sn y principal', '0982547851');

COMMIT;