package me.j3lt3.nlAPI.database;

public class DatabaseConfig {

    private String host;
    private int port;
    private String database;
    private String username;
    private String password;

    public DatabaseConfig(String host, String database, String username, String password) {
        this.host = host;
        this.port = 3306;
        this.database = database;
        this.username = username;
        this.password = password;
    }

    public DatabaseConfig(String host, int port, String database, String username, String password) {
        this.host = host;
        this.port = port;
        this.database = database;
        this.username = username;
        this.password = password;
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
