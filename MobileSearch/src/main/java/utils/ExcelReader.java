package utils;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;

public class ExcelReader {
    public static String getCellValue(String fileName, String sheetName, int row, int col) throws Exception {
        FileInputStream fis = new FileInputStream("src/test/resources/" + fileName);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet(sheetName);
        String value = sheet.getRow(row).getCell(col).getStringCellValue();
        wb.close();
        return value;
    }
}