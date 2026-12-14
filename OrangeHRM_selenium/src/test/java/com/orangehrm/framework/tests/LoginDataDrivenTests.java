package com.orangehrm.framework.tests;

import com.orangehrm.framework.base.BaseTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

public class LoginDataDrivenTests extends BaseTest {

    //Logger
    private static final Logger log = LogManager.getLogger(LoginDataDrivenTests.class);

    //Excel Data-Driven Test
    @Test(
         dataProvider = "loginExcel",
         dataProviderClass = LoginDataDrivenTests.class,
         groups = "regression",
         description = "Login tests using Excel"
    )

    public void loginFromExcel(
            String username,
            String password,
            String expected) {
        checkLogin(username, password, expected);
    }
}
