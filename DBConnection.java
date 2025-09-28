package Configuration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/gestion_employe";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";

    private static Connection connect = null;

    public static Connection getConnect() throws SQLException {
        if (connect == null || connect.isClosed())
            connect = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        return connect;
    }
}
