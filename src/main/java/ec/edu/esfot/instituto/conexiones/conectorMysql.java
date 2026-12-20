package ec.edu.esfot.instituto.conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectorMysql {
    private static final String url = "jdbc:mysql://127.0.0.1:3306/instituto";
    private static final String usuario =  System.getenv("MYSQL_USER");
    private static final String contrasena = System.getenv("MYSQL_PASSWORD");

    public static Connection conectar() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL no encontrado: " + e.getMessage(), e);
        }
        return DriverManager.getConnection(url, usuario, contrasena);
    }

    public static void main(String[] args) throws SQLException {
        System.out.println("Conectando a: " + url);
        System.out.println("usuario: " + usuario);

        try (Connection conexion = conectar()) {
            System.out.println("Conexión exitosa a MySQL");
            System.out.println("Catálogo actual: " + conexion.getCatalog());
            System.out.println("Versión del servidor: " + conexion.getMetaData().getDatabaseProductVersion());
            System.out.println("Driver: " + conexion.getMetaData().getDriverName()
                    + " " + conexion.getMetaData().getDriverVersion());
        } catch (SQLException e) {
            System.err.println("Error de conexión: " + e.getMessage());
            System.err.println("SQLState: " + e.getSQLState());
            System.err.println("ErrorCode: " + e.getErrorCode());
        }
    }
}

