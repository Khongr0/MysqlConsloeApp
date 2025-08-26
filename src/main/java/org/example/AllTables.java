package org.example;

import java.sql.*;

public class AllTables {
    public static void showTables() {
        try (Connection connection = MysqlConfig.getConnection()) {
            String q = "show tables";
            try (Statement statement = connection.createStatement();
                 ResultSet resultSet = statement.executeQuery(q)) {
                System.out.println("Список таблиц ");
                while (resultSet.next()) {
                    String tableName = resultSet.getString(1);
                    System.out.println(tableName);
                }
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
