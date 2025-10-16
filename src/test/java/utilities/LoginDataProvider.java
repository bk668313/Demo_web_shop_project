package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {

    @DataProvider(name = "LoginData")
    public Object[][] getData() throws IOException {
        
        String path = ".\\TestData\\demo.xlsx";
        ExcelUtility xlutil = new ExcelUtility(path);

        int totalrow = xlutil.getRowCount("Sheet1");
        int totalcols = xlutil.getCellCount("Sheet1", 1);

        String[][] loginData = new String[totalrow][totalcols];

        for (int i = 1; i <= totalrow; i++) {
            for (int j = 0; j < totalcols; j++) {
                loginData[i - 1][j] = xlutil.getCellDat("Sheet1", i, j);
            }
        }
        return loginData;//written 2 dimentional array
    }
}
