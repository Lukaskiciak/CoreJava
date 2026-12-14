package com.orangehrm.framework.tests;

import com.orangehrm.framework.base.BaseTest;
import com.orangehrm.framework.pages.DashboardPage;
import com.orangehrm.framework.pages.LoginPage;
import com.orangehrm.framework.utils.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {
    private static final Logger log = LogManager.getLogger(LoginTests.class);
    //valid login
    @Test(priority = 1, groups = {"smoke"})
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        DashboardPage dashboardPage =
                new DashboardPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Dashboard was not displayed"
        );

        log.info("Valid Login Test Passed");
    }
    //invalid login
    @Test(priority = 2, groups = {"regression"})
    public void invalidLoginTest() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("InvalidUser", "WrongPassword");

        Assert.assertTrue(
                driver.getPageSource().contains("Invalid credentials"),
                "Invalid login message was not displayed"
        );

        log.info("Invalid Login Test Passed");
    }
}
