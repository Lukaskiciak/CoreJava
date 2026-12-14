package com.orangehrm.framework.data;

import com.orangehrm.framework.utils.ExcelReader;
import com.orangehrm.framework.utils.JsonReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.DataProvider;

import java.io.IOException;

public class LoginDataProvider {
    private static final Logger log = LogManager.getLogger(LoginDataProvider.class);

    @DataProvider(name = "loginExcel")
    public static Object[][] fromExcel() throws IOException {
        log.info("Preparing login test data from Excel");
        return ExcelReader.readSheet("testdata/login-data.xlsx", "Sheet1");
    }

    @DataProvider(name = "loginJson")
    public static Object[][] fromJson() {
        log.info("Preparing login test data from JSON");
        return JsonReader.readList("testdata/login-data.json", LoginData.class).stream()
                .map(d -> new Object[] {
                        d.username(),
                        d.password(),
                        d.expected()
                })
                .toArray(Object[][]::new);
    }
}
