

package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/docker_db",
                    "postgres",
                    "123"
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}