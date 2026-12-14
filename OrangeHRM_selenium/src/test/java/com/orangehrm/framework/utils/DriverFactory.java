package com.orangehrm.framework.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
    private static final Logger log = LogManager.getLogger(DriverFactory.class);

    //ThreadLocal WebDriver
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    //Initialise browser
    public static void initDriver(String browser) {
        WebDriver newDriver;

        if(browser.equalsIgnoreCase("chrome")) {
            newDriver = new ChromeDriver();
        } else if(browser.equalsIgnoreCase("firefox")) {
            newDriver = new FirefoxDriver();
        } else if(browser.equalsIgnoreCase("edge")) {
            newDriver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Browser not supported: " + browser);
        }

        driver.set(newDriver);
        log.info("{} browser driver initialised", browser);
    }

    //Get WebDriver instance
    public static WebDriver getDriver() {
        return driver.get();
    }

    //Quit browser
    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            log.info("WebDriver session quit successfully");
            driver.remove();
        }
    }
}
