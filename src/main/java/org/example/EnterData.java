package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class EnterData {
     public static void execute(Scanner sc) {
         String tbName = MysqlConfig.getTable();
         if (tbName == null || tbName.isEmpty()) {
             System.out.print("Таблица не выбрана.\n");
             return;
         }
         try (Connection connection = MysqlConfig.getConnection()) {
             String dbname = MysqlConfig.getDatabaseName();

             try (PreparedStatement psUse = connection.prepareStatement("use " + dbname)) {
                 psUse.executeUpdate();
             }
//             String tbName = MysqlConfig.getTable();

             String checkTableSQL = "show tables like ?";
             try (PreparedStatement psCheck = connection.prepareStatement(checkTableSQL)) {
                 psCheck.setString(1, tbName);
                 try (ResultSet rs = psCheck.executeQuery()) {
                     if (!rs.next()) {
                         System.out.println("Table " + tbName + " does not exist");
                         return;
                     }
                 }
             }

             String name = checkName(sc);
             int age = getAgeInput(sc);
             double salary = getDoubleInput(sc);
             String insertSQL = "insert into " + tbName + "(name, age, salary) values(?,?,?)";
             try (PreparedStatement psInsert = connection.prepareStatement(insertSQL)) {
                 psInsert.setString(1, name);
                 psInsert.setInt(2, age);
                 psInsert.setDouble(3, salary);
                 psInsert.executeUpdate();
                 System.out.println("поля добавлены в бд");
                 System.out.println("\nВведенные данные:\nИмя: " + name + "\nВозраст: " + age + "\nЗарплата: " + salary + "\n");
             } catch (Exception e) {
                 System.out.println("Ошибка при добавлении в БД: " + e.getMessage());}

         } catch (SQLException e) {
             throw new RuntimeException(e);
         }

     }

    private static double getDoubleInput(Scanner sc) {
        while (true) {
            try {
                System.out.print("Введите зарплату: ");
                String input = sc.nextLine();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число ");
            }
        }
    }

    private static String checkName(Scanner sc) {
        final String NAME_PATTERN = "^[A-Za-zА-Яа-яЁё\\s\\-'’]+$";
        while (true) {
            System.out.print("Введите имя: ");
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Ошибка: имя не может быть пустым");
                continue;
            }
            if (!input.matches(NAME_PATTERN)) {
                System.out.println("Ошибка: имя должно содержать только буквы, пробелы, апострофы и дефисы");
                continue;
            }

            return input;
        }
    }
    private static int getAgeInput(Scanner sc) {
        final int MIN_AGE = 18;
        final int MAX_AGE = 120;
        while(true) {
            try {
                System.out.print("Введите возраст (" + MIN_AGE + "-" + MAX_AGE + "): ");
                String input = sc.nextLine().trim();

                if(input.isEmpty()) {
                    System.out.println("Ошибка: возраст не может быть пустым");
                    continue;
                }

                int age = Integer.parseInt(input);

                if(age < MIN_AGE) {
                    System.out.println("Ошибка: возраст не может быть меньше " + MIN_AGE);
                } else if(age > MAX_AGE) {
                    System.out.println("Ошибка: возраст не может превышать " + MAX_AGE);
                } else {
                    return age;
                }

            } catch(NumberFormatException e) {
                System.out.println("Ошибка: введите целое число");
            }
        }
    }

}
