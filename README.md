#  Proyecto Java – Gestión de Clientes con Login

Este proyecto es una aplicación de escritorio desarrollada en **Java**, que implementa un sistema de **inicio de sesión** y **gestión de clientes**, siguiendo el patrón de arquitectura **MVC (Modelo – Vista – Controlador)** y utilizando **Maven** para la gestión del proyecto.

##  Características principales

-  Sistema de autenticación (Login)
-  Gestión de clientes (CRUD)
-  Arquitectura MVC
-  Conexión a base de datos mediante DAO
-  Validaciones de datos
-  Interfaz gráfica con Java Swing
-  Proyecto gestionado con Maven

##  Tecnologías utilizadas

- **Java JDK 21**
- **Maven**
- **Java Swing**
- **JDBC**
- **IntelliJ IDEA** (recomendado)

##  Estructura del proyecto

´´´ bash
src/main/java/org/example
│
├── controlador
│ ├── ClienteController.java
│ └── LoginController.java
│
├── dao
│ ├── ClienteDAO.java
│ ├── UsuarioDAO.java
│ ├── Conexion.java
│ └── IDAO.java
│
├── modelo
│ ├── Persona.java
│ └── Cliente.java
│
├── vista
│ ├── LoginFrame.java
│ └── ClienteFrame.java
│
├── util
│ ├── Constantes.java
│ └── Validaciones.java
│
└── Main.java
´´´

## Ejecución del proyecto

1. Clona el repositorio:
```bash
git clone https://github.com/cepedajefferson077-dot/EXAMEN_RECUPERACION_POO_2025B.git



