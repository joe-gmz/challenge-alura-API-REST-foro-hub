# 🚀 Foro Hub - Alura Challenge

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)

API REST diseñada para replicar el funcionamiento de un foro de discusión, permitiendo la gestión integral de tópicos con persistencia de datos y validaciones de reglas de negocio profesionales.
Este proyecto nace como desafio personal para poner en practicas mis conocimientos como desarrolador back-end en formación con el apoyo de Alura LATAM.

---

## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 17.
* **Framework:** Spring Boot 3.
* **Base de Datos:** MySQL.
* **Persistencia:** Spring Data JPA / Hibernate.
* **Migraciones:** Flyway.
* **Documentación/Pruebas:** Insomnia.

---

## 🌟 Funcionalidades Key

* **CRUD Completo:** Registro, listado, detalle, actualización y eliminación de tópicos.
* **Eliminado Lógico:** Los registros se desactivan mediante un estado, preservando la integridad de los datos.
* **Validaciones:** Integridad de datos garantizada mediante `@Valid` y DTOs específicos.
* **Paginación:** Listado optimizado con capacidad de ordenamiento dinámico.

---

##👤 Autor
Desarrollado por https://github.com/joe-gmz/  para el Challenge de Alura Latam.

---

## 📂 Estructura del Proyecto

Organización profesional basada en una arquitectura limpia:

```text
src/main/java/com.alura.forohub.api
├── controller
│   └── TopicoController.java         # Endpoints de la API
├── domain.topico
│   ├── Topico.java                   # Entidad JPA
│   ├── TopicoRepository.java         # Interfaz de persistencia
│   └── (Records DTOs)                # DatosRegistro, Lista, Actualizacion, Detalle
├── infra
│   └── GestorDeErrores.java          # Manejo global de excepciones
└── ChallengeforohubApplication.java  # Clase principal (Runnable)



