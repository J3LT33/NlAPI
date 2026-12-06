package me.j3lt3.nlAPI.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {

    private Connection connection;
    private DatabaseConfig config;

    public DatabaseManager(DatabaseConfig config) {
        this.config = config;
        connect();
    }

    public void connect() {
        try {
            if (connection != null && !connection.isClosed()) return;

            String url = "jdbc:mysql://" +
                    config.getHost() + ":" +
                    config.getPort() + "/" +
                    config.getDatabase() +
                    "?sslMode=PREFERRED&connectTimeout=5000";

            connection = DriverManager.getConnection(
                    url,
                    config.getUsername(),
                    config.getPassword());

        } catch (SQLException e) {
            throw new RuntimeException("Database connection failed", e);
        }
    }

    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connect();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to get database connection", e);
        }
        return connection;
    }

    public void disconnect() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                connection = null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to disconnect from database", e);
        }
    }
}
