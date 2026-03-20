# evidencia-crud-proyecto-medico-web

## Español

### Descripción
Este proyecto es una aplicación web desarrollada en Java con Maven, JSP, Servlets, Tomcat, JDBC y MySQL. Su propósito es gestionar pacientes mediante un módulo CRUD completo desde una interfaz web.

### Objetivo
Construir una solución web funcional que permita registrar, consultar, actualizar y eliminar pacientes, conectando formularios JSP con Servlets y persistiendo la información en una base de datos MySQL.

### Funcionalidades
- Registrar pacientes
- Consultar pacientes
- Editar pacientes
- Eliminar pacientes

### Tecnologías utilizadas
- Java
- Maven
- JSP
- Servlets
- Apache Tomcat
- JDBC
- MySQL
- Apache NetBeans

### Estructura del proyecto

``` 
    evidenciaCrudProyectoMedicoWeb/
    ├── .gitignore
    ├── nb-configuration.xml
    ├── pom.xml
    ├── README.md
    └── src/
        └── main/
            ├── java/
            │   └── com/
            │       └── mycompany/
            │           └── evidenciacrudproyectomedicoweb/
            │               ├── conexion/
            │               │   └── ConexionBD.java
            │               ├── dao/
            │               │   └── PacienteDAO.java
            │               ├── modelo/
            │               │   └── Paciente.java
            │               └── servlet/
            │                   └── PacienteServlet.java
            └── webapp/
                ├── index.jsp
                ├── listar.jsp
                └── editar.jsp
``` 

### Arquitectura
El proyecto está organizado en capas para separar responsabilidades:
- `conexion`: administra la conexión a la base de datos
- `modelo`: representa la entidad Paciente
- `dao`: contiene la lógica de acceso a datos y operaciones CRUD
- `servlet`: procesa las peticiones HTTP y conecta la vista con la lógica
- `webapp`: contiene las páginas JSP que interactúan con el usuario

### Propósito académico
Este proyecto fue elaborado como evidencia académica para demostrar el desarrollo de módulos web codificados y probados, integrando formularios HTML/JSP, Servlets y conexión a bases de datos con JDBC.

---

## English

### Description
This project is a web application developed in Java using Maven, JSP, Servlets, Tomcat, JDBC, and MySQL. Its purpose is to manage patients through a complete CRUD module from a web interface.

### Objective
To build a functional web solution that allows creating, retrieving, updating, and deleting patient records by connecting JSP forms with Servlets and storing the information in a MySQL database.

### Features
- Register patients
- Retrieve patients
- Edit patients
- Delete patients

### Technologies Used
- Java
- Maven
- JSP
- Servlets
- Apache Tomcat
- JDBC
- MySQL
- Apache NetBeans

### Project Structure

``` 
    evidenciaCrudProyectoMedicoWeb/
    ├── .gitignore
    ├── nb-configuration.xml
    ├── pom.xml
    ├── README.md
    └── src/
        └── main/
            ├── java/
            │   └── com/
            │       └── mycompany/
            │           └── evidenciacrudproyectomedicoweb/
            │               ├── conexion/
            │               │   └── ConexionBD.java
            │               ├── dao/
            │               │   └── PacienteDAO.java
            │               ├── modelo/
            │               │   └── Paciente.java
            │               └── servlet/
            │                   └── PacienteServlet.java
            └── webapp/
                ├── index.jsp
                ├── listar.jsp
                └── editar.jsp
``` 

### Architecture
The project is organized in layers to separate responsibilities:
- `conexion`: manages the database connection
- `modelo`: represents the Patient entity
- `dao`: contains the data access logic and CRUD operations
- `servlet`: processes HTTP requests and connects the view with the logic
- `webapp`: contains the JSP pages used by the user interface

### Academic Purpose
This project was created as academic evidence to demonstrate the development of coded and tested web modules, integrating HTML/JSP forms, Servlets, and JDBC-based database connectivity.