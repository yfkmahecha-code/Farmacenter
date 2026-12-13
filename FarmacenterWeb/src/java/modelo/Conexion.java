package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/farmacenter_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "Rast152634";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static Connection obtenerConexion() {
        try {
            Class.forName(DRIVER);
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Falta agregar mysql-connector-j.jar en Libraries del proyecto: " + e.getMessage(), e);
        } catch (SQLException e) {
            throw new RuntimeException("Error al conectar con farmacenter_db en MySQL: " + e.getMessage(), e);
        }
    }
}
