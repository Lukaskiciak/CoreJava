package com.orangehrm.framework.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;

import java.io.IOException;
import java.io.InputStream;

//To read Excel file or data and convert it into an Object[][]array for testing
public final class ExcelReader {
    private static final Logger log = LogManager.getLogger(ExcelReader.class);
    private ExcelReader() {}

    public static Object[][] readSheet(String resourcePath, String sheetName) throws IOException {
        try (InputStream in = ExcelReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if(in == null) {
                throw new IllegalArgumentException("File not found: " + resourcePath);
            }

            try(Workbook workbook = WorkbookFactory.create(in)) {
                Sheet sheet = workbook.getSheet(sheetName);

                if(sheet == null) {
                    throw new IllegalArgumentException("Sheet not found: " + sheetName);
                }

                log.info("Reading Excel test data: {}, sheet: {}", resourcePath, sheetName);
                DataFormatter formatter = new DataFormatter();

                int rowCount = sheet.getLastRowNum();
                int colCount = sheet.getRow(0).getLastCellNum();

                Object[][] data = new Object[rowCount][colCount];

                for(int r = 1; r <= rowCount; r++) {
                    Row row = sheet.getRow(r);

                    for (int c = 0; c< colCount; c++) {
                        data[r-1][c] = formatter.formatCellValue(row == null ? null : row.getCell(c));
                    }
                }

                log.info("Loaded {} data rows from Excel", rowCount);
                return data;
            }
        } catch (IOException e) {
            log.error("Could not read Excel file: {}", resourcePath, e);
            throw new RuntimeException("Could not read Excel file", e);
        }
    }
}
