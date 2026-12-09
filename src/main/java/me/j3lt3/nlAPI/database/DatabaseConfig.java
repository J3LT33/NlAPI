package me.j3lt3.nlAPI.database;

import org.bukkit.configuration.file.FileConfiguration;

public class DatabaseConfig {

    private DatabaseType type;
    private String host;
    private int port;
    private String database;
    private String username;
    private String password;

    public DatabaseConfig(FileConfiguration config) {
        try {
            this.type = DatabaseType.valueOf(config.getString("type", "H2").toUpperCase());
        } catch (IllegalArgumentException e) {
            this.type = DatabaseType.H2;
        }

        this.host = config.getString("host", "localhost");
        this.port = config.getInt("port", 3306);
        this.database = config.getString("database", "database");
        this.username = config.getString("username", "root");
        this.password = config.getString("password", "");
    }

    public DatabaseConfig(DatabaseType type, String host, int port, String database, String username, String password) {
        this.type = type;
        this.host = host;
        this.port = port;
        this.database = database;
        this.username = username;
        this.password = password;
    }

    public void setType(DatabaseType type) {
        this.type = type;
    }
    public void setHost(String host) {
        this.host = host;
    }
    public void setPort(int port) {
        this.port = port;
    }
    public void setDatabase(String database) {
        this.database = database;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public DatabaseType getType() {
        return type;
    }
    public String getHost() {
        return host;
    }
    public int getPort() {
        return port;
    }
    public String getDatabase() {
        return database;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
}
