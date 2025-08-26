//package org.example;
//
//import java.sql.*;
//import java.util.List;
//import java.util.Scanner;
//
//public class ShowData {
//    private static boolean hasTables(Connection connection) throws SQLException {
//        try (Statement statement = connection.createStatement();
//             ResultSet resultSet = statement.executeQuery("SHOW TABLES")) {
//            return resultSet.next(); // Если есть хотя бы одна таблица — возвращает true
//        }
//    }
//
//    public static void execute(Scanner sc) {
//        try (Connection connection = MysqlConfig.getConnection()) {
//            // Проверяем, есть ли таблицы в базе данных
//            if (!hasTables(connection)) {
//                throw new SQLException("В базе данных нет таблиц.");
//            }
//
//
//        while (true) {
//            System.out.print("Введите имя таблицы, из которой нужно вывести данные: ");
//            String tablename = sc.nextLine();
//            try (Connection connection = MysqlConfig.getConnection()) {
//                boolean tableExists = false;
//                String query = "show tables";
//                try (Statement statement = connection.createStatement();
//                     ResultSet resultSet = statement.executeQuery(query)) {
//
//                    while (resultSet.next()) {
//                        String existingTable = resultSet.getString(1);
//                        if (existingTable.equalsIgnoreCase(tablename)) {
//                            tableExists = true;
//                            break;
//                        }
//                    }
//                    if (!tableExists) {
//                        System.out.println("Таблицы " + tablename + " нет в базе данных");
//                    } else {
//                        System.out.println("Таблица " + tablename + " найдена.");
//                        displayTableData(connection, tablename);
//                        break;
//                    }
//                } catch (SQLException e) {
//                    System.out.println("Ошибка при проверке таблицы: " + e.getMessage());
//                }
//            } catch (SQLException e) {
//                System.out.println("Ошибка подключения к базе данных: " + e.getMessage());
//            }
//        }
//    }
//
//    private static void displayTableData(Connection connection, String tablename) {
//        String sql = "SELECT * FROM " + tablename;
//        try (Statement stmt = connection.createStatement();
//             ResultSet rs = stmt.executeQuery(sql)) {
//
//            // Получаем метаданные ResultSet для получения имен столбцов
//            ResultSetMetaData metaData = rs.getMetaData();
//            int columnCount = metaData.getColumnCount();
//
//            // Выводим имена столбцов
//            for (int i = 1; i <= columnCount; i++) {
//                System.out.print(metaData.getColumnName(i) + "\t");
//            }
//            System.out.println();
//
//            // Выводим данные
//            while (rs.next()) {
//                for (int i = 1; i <= columnCount; i++) {
//                    System.out.print(rs.getString(i) + "\t");
//                }
//                System.out.println();
//            }
//
//        } catch (SQLException e) {
//            System.out.println("Ошибка при выводе данных из таблицы: " + e.getMessage());
//        }
//    }
//}

package org.example;

import java.sql.*;
import java.util.Scanner;

public class ShowData {

    private static boolean hasTables(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SHOW TABLES")) {
            return resultSet.next(); // Если есть хотя бы одна таблица — возвращает true
        }
    }

    public static void execute(Scanner sc) {
        try (Connection connection = MysqlConfig.getConnection()) {
            // Проверяем, есть ли таблицы в базе данных
            if (!hasTables(connection)) {
                throw new SQLException("В базе данных нет таблиц.");
            }

            while (true) {
                System.out.print("Введите имя таблицы, из которой нужно вывести данные (чтобы выйти в меню введите -1):");
                String tablename = sc.nextLine();

                if (tablename.equals("-1")) {
                    System.out.println("Выход в меню");
                    break;
                }

                if (tableExists(connection, tablename)) {
                    System.out.println("Таблица " + tablename + " найдена.");
                    displayTableData(connection, tablename);
                    break;
                } else {
                    System.out.println("Таблицы " + tablename + " нет в базе данных.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static boolean tableExists(Connection connection, String tablename) throws SQLException {
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SHOW TABLES")) {

            while (resultSet.next()) {
                if (resultSet.getString(1).equalsIgnoreCase(tablename)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static void displayTableData(Connection connection, String tablename) {
        String sql = "SELECT * FROM " + tablename;
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            // Получаем метаданные ResultSet для получения имен столбцов
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            // Выводим имена столбцов
            for (int i = 1; i <= columnCount; i++) {
                System.out.print(metaData.getColumnName(i) + "\t");
            }
            System.out.println();

            // Выводим данные
            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(rs.getString(i) + "\t");
                }
                System.out.println();
            }

        } catch (SQLException e) {
            System.out.println("Ошибка при выводе данных из таблицы: " + e.getMessage());
        }
    }
}
