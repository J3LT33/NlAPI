package me.j3lt3.nlAPI.database;

import me.j3lt3.nlAPI.NlAPI;

import java.io.File;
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

            String url;

            if (config.getType() == DatabaseType.MYSQL) {
                url = "jdbc:mysql://" +
                        config.getHost() + ":" +
                        config.getPort() + "/" +
                        config.getDatabase() +
                        "?sslMode=PREFERRED&connectTimeout=5000";

                connection = DriverManager.getConnection(
                        url,
                        config.getUsername(),
                        config.getPassword());

            } else if (config.getType() == DatabaseType.H2) {
                Class.forName("org.h2.Driver");
                File folder = new File(
                        NlAPI.getPlugin().getDataFolder(),
                        "database"
                );

                if (!folder.exists() && !folder.mkdirs()) {
                    throw new SQLException(
                            "Could not create database folder!"
                    );
                }

                File databaseFile = new File(
                        folder,
                        config.getDatabase()
                );

                url = "jdbc:h2:file:" +
                        databaseFile.getAbsolutePath() +
                        ";DB_CLOSE_ON_EXIT=FALSE";

                connection = DriverManager.getConnection(url);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Database connection failed", e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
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

    public DatabaseConfig getConfig() {
        return config;
    }
}
