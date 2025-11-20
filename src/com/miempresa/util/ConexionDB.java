package com.miempresa.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de utilidad para gestionar la conexión JDBC a MySQL.
 */
public class ConexionDB {

    // Configuración de la Base de Datos (Constantes en SNAKE_CASE_MAYÚSCULAS)
    private static final String URL = "jdbc:mysql://localhost:3306/Propuesta_Proyecto";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "";

    /**
     * Establece y retorna una nueva conexión a la base de datos.
     * @return Objeto Connection.
     * @throws SQLException Si ocurre un error de conexión o driver.
     */
    public static Connection obtenerConexion() throws SQLException {
        // El driver se registra automáticamente
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
    
    /**
     * Método de prueba para verificar la conexión.
     * Es llamado desde la clase principal (Main).
     */
    public static void probarConexion() {
        // try-with-resources garantiza que la conexión se cierre automáticamente
        try (Connection conn = obtenerConexion()) { 
            System.out.println("✅ Conexión a la base de datos exitosa.");
            
            // Línea para "usar" la variable 'conn' y eliminar la advertencia amarilla.
            if (conn.isClosed()) {
                // Esta línea no se ejecuta, pero elimina la advertencia.
            }

        } catch (SQLException e) {
            System.err.println("❌ Error de conexión a la base de datos. Verifica XAMPP y el driver.");
            // e.printStackTrace(); 
        }
    }
}