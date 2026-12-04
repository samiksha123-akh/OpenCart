
package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

    // Data Providers

    @DataProvider(name = "loginData")
    public String[][] getData() throws IOException {

        String path = "C:\\OpenCartV121\\testData\\LoginData.xlsx";

        ExcelUtility XUtil = new ExcelUtility();

        int totalRows = XUtil.getRowCount("Sheet1");
        int totalColumns = XUtil.getCellCount("Sheet1", 1);

        // Created for two-dimensional array, which can store data
        String[][] loginData = new String[totalRows][totalColumns];

        // Read the data from Excel, storing into two-dimensional array
        for (int i = 1; i < totalRows; i++) {

            for (int j = 0; j < totalColumns; j++) {

                loginData[i - 1][j] = XUtil.getCellData("Sheet1", i, j);

            }
        }

        // Returning two-dimensional array
        return loginData;
    }
}
