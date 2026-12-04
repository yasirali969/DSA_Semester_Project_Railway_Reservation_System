
package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDb {

    private static ConnectionDb instance = null;
    private static Connection conn = null;

    private String url = "jdbc:mysql://localhost:3306/Railway";
    private String user = "root";
    private String password = "Babar56@";

    private ConnectionDb() {
        connect();
    }

    private void connect() {

        try {
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected Successfully!");

        } catch (SQLException e) {
            System.out.println("Connection Failed!");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() {

        if (instance == null) {
            instance = new ConnectionDb();
        }

        try {
            if (conn == null || conn.isClosed()) {
                instance.connect();
            }
        } catch (SQLException e) {
            System.out.println("Checking connection failed!");
            e.printStackTrace();
        }

        return conn;
    }
}
