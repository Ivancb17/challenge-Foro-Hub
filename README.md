Foro Hub API 🚀
Challenge Backend - Oracle Next Education + Alura Latam

Este proyecto es una API REST desarrollada en Java para simular el funcionamiento de un foro, donde los usuarios pueden interactuar a través de la creación, consulta, actualización y eliminación de tópicos de discusión.

🛠️ Tecnologías Utilizadas:
*Java 17
*Spring Boot 3
*Maven (Gestor de dependencias)
*MySQL (Base de Datos)
*Spring Data JPA & Hibernate
*Flyway (Migraciones de base de datos)
*Spring Security (Autenticación y Autorización)
*Auth0 JWT (JSON Web Tokens para seguridad)
*Insomnia (Pruebas de endpoints)


📋 Funcionalidades
1. Gestión de Tópicos (CRUD)
*Registro: Permite crear nuevos tópicos con título, mensaje, autor y curso.
*Listado: Consulta de todos los tópicos almacenados.
*Detalle: Visualización de un tópico específico por su ID.
*Actualización: Modificación parcial o total de los datos de un tópico (título y mensaje).
*Eliminación: Borrado físico de los registros de la base de datos.

2. Seguridad y Autenticación
*Login de Usuarios: Sistema de autenticación que valida credenciales y devuelve un token JWT.
*Acceso Restringido: Los endpoints de tópicos están protegidos; solo usuarios autenticados con un token válido pueden interactuar con la API.

3. Validaciones de Integridad
*Restricción de Duplicados: Se implementó una lógica a nivel de base de datos y aplicación para evitar tópicos con títulos y mensajes idénticos.
*Validación de Datos: Uso de Bean Validation (@Valid, @NotNull, @NotBlank) para asegurar la calidad de la información recibida.


🗄️ Base de Datos
*El proyecto utiliza Flyway para gestionar el esquema de la base de datos de forma evolutiva.
*V1: Creación de la tabla topicos.
*V2: Creación de la tabla usuarios para el sistema de login.
*V3: Implementación de un índice único (constraint unique) para las columnas titulo y mensaje.


🚀 Cómo Ejecutar el Proyecto
1- Clona el repositorio.
2- Configura tus credenciales de MySQL en el archivo src/main/resources/application.properties.
3- Ejecuta la aplicación a través de tu IDE (IntelliJ recomendado) o mediante Maven.
4- Las migraciones de Flyway se ejecutarán automáticamente al iniciar.
5- Usa Insomnia o Postman para interactuar con los endpoints.


🌟 Próximas Mejoras (Wildcard)
*Implementar paginación en el listado de tópicos para mejorar el rendimiento.
*Agregar un sistema de respuestas para cada tópico.
*Implementar "Soft Delete" para mantener un historial de tópicos eliminados.

Desarrollado por [Pablo Cabrera]


https://github.com/user-attachments/assets/b4fa53e6-6e8e-4f61-81da-7e4a017943e0

