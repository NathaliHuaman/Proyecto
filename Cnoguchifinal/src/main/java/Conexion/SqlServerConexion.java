package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SqlServerConexion {

    public static Connection getConexion() {
        Connection con = null;
        try {
            // Cargar el driver de SQL Server
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            // URL de conexión a SQL Server
            // Ajusta el puerto, el nombre de la base de datos, usuario y contraseña
            String url = "jdbc:sqlserver://localhost:1433;databaseName=CNOGUCHI;encrypt=true;trustServerCertificate=true";
            String usr = "sa";       // tu usuario de SQL Server
            String psw = "123";    // tu contraseña

            // Crear la conexión
            con = DriverManager.getConnection(url, usr, psw);

        } catch (ClassNotFoundException e) {
            System.out.println("Error >> driver no instalado: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error >> de conexión con la BD: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error >> general: " + e.getMessage());
        }
        return con;
    }

    public static void closeConexion(Connection con) {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
            }
        } catch (SQLException e) {
            System.out.println("Problemas al cerrar la conexión");
        }
    }
}
