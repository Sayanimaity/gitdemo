package utilities;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.*;

public class ExcelUtils {

    static XSSFWorkbook wb;
    static XSSFSheet sheet;

    public static String getData(int row, int col) throws Exception {

        FileInputStream fis =
            new FileInputStream("src/test/resources/TestData.xlsx");

        wb = new XSSFWorkbook(fis);
        sheet = wb.getSheetAt(0);

        return sheet.getRow(row).getCell(col).toString();
    }
}