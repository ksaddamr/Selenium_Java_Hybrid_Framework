
package com.automation.utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;

public class ExcelUtils {

    public static Object[][] getExcelData() throws Exception {

        String filePath = System.getProperty("user.dir")
                + "/src/test/resources/testdata/LoginTestData.xlsx";

        try (FileInputStream file = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(file)) {

            Sheet sheet = workbook.getSheet("LoginData");

            int totalRows = sheet.getLastRowNum();
            int totalColumns = sheet.getRow(0).getLastCellNum();

            Object[][] data = new Object[totalRows][totalColumns];
            

            System.out.println("Total Rows: " + totalRows);
            System.out.println("Total Columns: " + totalColumns);

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= totalRows; i++) {

                for (int j = 0; j < totalColumns; j++) {

                    data[i - 1][j] = formatter.formatCellValue(
                            sheet.getRow(i).getCell(j));

                }
            }
            System.out.println("DataProvider Array Rows: " + data.length);
            System.out.println("DataProvider Array Columns: " + data[0].length);

            return data;
        }
    }
}
