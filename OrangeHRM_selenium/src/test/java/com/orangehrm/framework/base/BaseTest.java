package com.orangehrm.framework.base;

import com.orangehrm.framework.pages.LoginPage;
import com.orangehrm.framework.utils.ConfigReader;
import com.orangehrm.framework.utils.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    private static final Logger log = LogManager.getLogger(BaseTest.class);

    //Shared WebDriver
    protected WebDriver driver;

    //Page object
    protected LoginPage loginPage;

    //Runs before every test method
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        log.info("Starting test setup");

        //Initialize browser
        DriverFactory.initDriver(ConfigReader.get("browser"));
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();

        System.out.println("Browser closed successfully");
    }
}
