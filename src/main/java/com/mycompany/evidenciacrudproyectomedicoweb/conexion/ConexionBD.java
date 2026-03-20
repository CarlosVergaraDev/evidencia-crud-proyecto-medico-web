package com.mycompany.evidenciacrudproyectomedicoweb.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    
    // Estimada instructora resolvi un problema de accesibilidad de Tomcat, tuve que colocar en la ruta de conexion con MYSQL el localhost asi, pero puede cambiar estos datos según la configuración local de MySQL de su equipo
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/proyecto_medico?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver de MySQL.", e);
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}