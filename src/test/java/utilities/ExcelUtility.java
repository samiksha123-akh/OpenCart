
package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;

public class ExcelUtility {

    public FileInputStream fi;
    public Workbook workbook;
    public Sheet sheet;
    public Row row;
    public Cell cell;

    // Get total number of rows
    public int getRowCount(String sheetName) throws IOException {

        fi = new FileInputStream("./testData/LoginData.xlsx");
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        int totalRows = sheet.getLastRowNum() + 1;

        workbook.close();
        fi.close();

        return totalRows;
    }

    // Get total number of columns
    public int getCellCount(String sheetName, int rownum) throws IOException {

        fi = new FileInputStream("./testData/LoginData.xlsx");
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);
        row = sheet.getRow(rownum);

        int totalColumns = row.getLastCellNum();

        workbook.close();
        fi.close();

        return totalColumns;
    }

    // Get cell data
    public String getCellData(String sheetName, int rownum, int colnum)
            throws IOException {

        fi = new FileInputStream("./testData/LoginData.xlsx");
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);
        row = sheet.getRow(rownum);
        cell = row.getCell(colnum);

        DataFormatter formatter = new DataFormatter();
        String data = formatter.formatCellValue(cell);

        workbook.close();
        fi.close();

        return data;
    }
}
