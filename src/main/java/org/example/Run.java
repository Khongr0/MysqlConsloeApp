package org.example;

import java.util.Scanner;
import java.sql.*;

public class Run  {
    public static void main(String[] args) {
        boolean exit = false;

        try (Connection connection = MysqlConfig.getConnection()) {
            String dbname = "stp2";
            String sq = "use " + dbname;

            try (PreparedStatement ps = connection.prepareStatement(sq)) {
                ps.executeUpdate();
            }
            MysqlConfig.setDatabaseName(dbname);
        } catch (SQLException e) {
            System.out.println(e);
        }
        Scanner sc = new Scanner(System.in);
        while (!exit) {
            System.out.println("1: Вывести все таблицы из MySQL");
            System.out.println("2: Создать таблицу в MySQL или выбрать созданную.");
            System.out.println("3:Ввод с клавиатуры значений ВСЕХ полей, сохранить их в MySQL с последующим выводом в консоль.");
            System.out.println("4: Сохранение всех результатов в MySQL с последующим выводом в консоль.");
            System.out.println("5: Сохранить результаты из MySQL в Excel и вывести их в консоль.");
            System.out.println("0: Выход");

            String input = sc.nextLine();
            switch (input) {
                case "1":
                    AllTables.showTables();
                    break;
                case "2":
                    CreateTb.createTable(sc);
                    break;
                case "3":
                    EnterData.execute(sc);
                    break;
                case "4":
                    ShowData.execute(sc);
                    break;
                case "5":
                    System.out.print("Введите путь к Excel-файлу(?название?.xlsx): ");
                    String filepath = sc.nextLine();
                    ExportToExcel.exportTableToExcel(filepath);
                    break;
                case "0":
                    exit = true;
                    System.out.println("Выход из программы");
                    break;
                default:
                    System.out.println("Неверное значение. Попробуйте снова ");
            }
        }
        MysqlConfig.shutdown();
        sc.close();

    }
}
