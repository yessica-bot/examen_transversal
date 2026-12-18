package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3307/biblioteca";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "Toki0Hote1";

    public static Connection getConexion() throws Exception {

        return DriverManager.getConnection(
                URL,
                USER,
                PASSWORD
        );
    }
}