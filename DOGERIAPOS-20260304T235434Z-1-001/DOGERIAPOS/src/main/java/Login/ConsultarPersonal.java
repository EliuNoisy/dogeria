/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Login;

import capa.datos.ConexionSQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author labitson
 */
public class ConsultarPersonal {

   public static boolean validarUsuarioAdmin(String usuario, String contraseña) throws ClassNotFoundException, SQLException {
    boolean acceso = false;

    // Conectar a SQL Server
    Connection conexion = ConexionSQL.getConexionSqlServer();
    String consulta = "SELECT * FROM Empleados WHERE Usuario = ? AND Contraseña = ? AND Puesto = 'Administrador'";

    try (PreparedStatement sentencia = conexion.prepareStatement(consulta)) {
        sentencia.setString(1, usuario);
        sentencia.setString(2, contraseña);

        // Ejecutar la consulta
        try (ResultSet resultado = sentencia.executeQuery()) {
            if (resultado.next()) {
                acceso = true; // Usuario válido
            }
        }
    }

    return acceso;
}
   public static boolean validarUsuarioCajero(String usuario, String contraseña) throws ClassNotFoundException, SQLException {
    boolean acceso = false;

    // Conectar a SQL Server
    Connection conexion = ConexionSQL.getConexionSqlServer();
    String consulta = "SELECT * FROM Empleados WHERE Usuario = ? AND Contraseña = ? AND Puesto = 'Cajero'";

    try (PreparedStatement sentencia = conexion.prepareStatement(consulta)) {
        sentencia.setString(1, usuario);
        sentencia.setString(2, contraseña);

        // Ejecutar la consulta
        try (ResultSet resultado = sentencia.executeQuery()) {
            if (resultado.next()) {
                acceso = true; // Usuario válido
            }
        }
    }

    return acceso;
}


}
