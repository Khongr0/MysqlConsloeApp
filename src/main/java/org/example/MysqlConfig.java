package org.example;

import java.sql.Connection;
import java.sql.SQLException;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

record MysqlConfig(){
    static final String MYSQL_URL = "jdbc:mysql://localhost:3306/";
    static final String LOGIN = "root";
    static final String PASSWORD = "postgres";
    static final HikariDataSource DATA_SOURCE;

    private static String database_name;
    private static String table;
    static {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(MYSQL_URL);
        config.setUsername(LOGIN);
        config.setPassword(PASSWORD);
        config.setMaximumPoolSize(10);
        DATA_SOURCE = new HikariDataSource(config);
    }
    public static Connection getConnection() throws SQLException{
        return DATA_SOURCE.getConnection();
    }
    public static void shutdown() {
        DATA_SOURCE.close();
    }
    public static String getDatabaseName() {
        return database_name;
    }
    public static void setDatabaseName(String dbname) {
        database_name = dbname;
    }
    public static String getTable() {
        return table;
    }
    public static void setTable(String tableName) {
        MysqlConfig.table = tableName;
    }

}