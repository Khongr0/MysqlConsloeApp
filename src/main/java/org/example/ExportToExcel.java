package org.example;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ExportToExcel {
    public static void exportTableToExcel(String filepath ) {
        try (Connection connection = MysqlConfig.getConnection()) {
            String dbname = MysqlConfig.getDatabaseName();

            try (PreparedStatement psUse = connection.prepareStatement("use " + dbname)) {
                psUse.executeUpdate();
            }
            String tbName = MysqlConfig.getTable();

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
            String printAll = "select * from " + tbName;
            try (PreparedStatement psPrint = connection.prepareStatement(printAll); ResultSet rs = psPrint.executeQuery()) {
                Workbook wb = new XSSFWorkbook();
                Sheet sheet = wb.createSheet("WorkersData");
                Row row = sheet.createRow(0);
                row.createCell(0).setCellValue("ID");
                row.createCell(1).setCellValue("Name");
                row.createCell(2).setCellValue("Age");
                row.createCell(3).setCellValue("Salary");

                int rowIndex = 1;
                while (rs.next()) {
                    Row row1 = sheet.createRow(rowIndex++);
                    row1.createCell(0).setCellValue(rs.getInt("id"));
                    row1.createCell(1).setCellValue(rs.getString("name"));
                    row1.createCell(2).setCellValue(rs.getInt("age"));
                    row1.createCell(3).setCellValue(rs.getDouble("salary"));
                }
                int columnCount = sheet.getRow(0).getPhysicalNumberOfCells();
                for (int i = 0; i < columnCount; i++) {
                    sheet.autoSizeColumn(i);
                }
                try (FileOutputStream fos = new FileOutputStream(filepath)) {
                    wb.write(fos);
                } catch (IOException e) {
                    System.out.println("Ошибка при записи Excel-файла " + e);
                } finally {
                    wb.close();
                    System.out.println("Данные успешно экспортированы в файл " + filepath);
                }

            } catch (SQLException e) {
                System.out.println("Ошибка при экспорте данных " + e);
            }
        } catch (IOException | SQLException e) {
            System.out.println("Ошибка призакрытии Excel файла " + e);
        }
    }

}
