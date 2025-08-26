package org.example;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class CreateTb {
    //    public static String promptTableName(Scanner sc) {
//        System.out.print("Введите названи таблицы: ");
//        String tableName = sc.nextLine();
//        if (!tableName.matches("\\w+ ")) {
//            throw new IllegalArgumentException("Недопусимое имя таблицы");
//        }
//        return tableName;
//    }
    public static String promptTableName(Scanner sc) {
        while (true) {
            try {
                System.out.print("Введите название таблицы: ");
                String tableName = sc.nextLine().trim();
//                if (!tableName.matches("^[a-zA-Z_0-9[\\w]{0,127}$")) {
//                    throw new IllegalArgumentException("Недопустимое имя таблицы");
//                }
                // Если введено чистое число (например, 99), выбрасываем ошибку
                if (tableName.matches("^\\d+$")) {
                    throw new IllegalArgumentException("Недопустимое имя таблицы (число без кавычек)");
                }

                // Если имя окружено обратными кавычками (`99`), принимаем его
                if (tableName.matches("^`[a-zA-Z0-9_]+`$")) {
                    return tableName; // Оставляем как есть, раз уже в кавычках
                }

                // Проверяем стандартное имя (буквы, цифры, _, без кавычек)
                if (!tableName.matches("^[a-zA-Z_][a-zA-Z_0-9]{0,127}$")) {
                    throw new IllegalArgumentException("Недопустимое имя таблицы");
                }
                return tableName;
            } catch (IllegalArgumentException e) {
                System.out.println("Недопустимое имя таблицы. Повторите ввод.");
            } catch (Exception e) {
                System.out.println("Произошла ошибка: " + e.getMessage());
                sc.nextLine();
            }
        }
    }



    public static void createTable(Scanner sc) {
        try (Connection connection = MysqlConfig.getConnection()) {
            String tableName = promptTableName(sc);
            String createTB = "create table if not exists " + tableName + " ("
                    + "id int primary key auto_increment, "
                    + "name TEXT, "
                    + "age integer, "
                    + "salary double"
                    + ")";

            try (PreparedStatement ps = connection.prepareStatement(createTB)) {
                ps.executeUpdate();
            }
            MysqlConfig.setTable(tableName);
            System.out.println("таблица " + tableName + " добавлена в бд " + MysqlConfig.getDatabaseName());

        } catch (SQLException e) {
            System.out.println("Недопустимое имя таблицы, попробуйте снова");
            promptTableName(sc);
        }
    }
}
