Backend - Sistema de Alumnos

API REST desarrollada con Spring Boot para la gestion de alumnos, materias y notas.
La base de datos MySQL se ejecuta mediante Docker.

---

## Variables de entorno
La aplicacion utiliza las siguientes variables:

DB_URI=jdbc:mysql://localhost:3306/alumnos_db  
DB_USER=root  
DB_PASSWORD=root  
DB_DRIVER=com.mysql.cj.jdbc.Driver  

---

## Instrucciones para ejecutar el proyecto

1. Clonar el repositorio
git clone https://github.com/JefferssonISWilches/backend-prueba-t-cnica-Full-Stack-Junior.git

2. Entrar al proyecto:
cd alumnos

3. Levantar la base de datos con Docker:
docker-compose up -d

4. Verificar que el contenedor esta activo:
docker ps

5. Ejecutar la aplicacion Spring Boot:
mvn spring-boot:run

6. Acceso a la API:

La API REST queda disponible en: http://localhost:8080

Datos de prueba:
Los datos de prueba se encuentran en el directorio: database/alumnos_db.dump


