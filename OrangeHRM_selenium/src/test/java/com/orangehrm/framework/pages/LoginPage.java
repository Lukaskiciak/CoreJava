package com.orangehrm.framework.pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    private static final Logger log = LogManager.getLogger(LoginPage.class);

    //Locators
    private By username = By.xpath("//input[@name='username']");
    private By password = By.xpath("//input[@name='password']");
    private By loginButton = By.xpath("//button[@type='submit");
    private By fieldError = By.xpath("//span[contains(@class,'oxd-input-field-error-message')]");
    private By errorMessage = By.cssSelector(".oxd-alert-content-text");

    //Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    //Enter username
    public void enterUsername(String user) {
        log.debug("Entering username");
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(username));

        element.clear();
        element.sendKeys(user);
    }

    //Enter password
    public void enterPassword(String pass) {
        log.debug("Entering password");
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(password));

        element.clear();
        element.sendKeys(pass);
    }

    //Click login button
    public void clickLogin() {
        log.info("Clicking Login button");
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(loginButton));

        element.click();
    }

    //Login method
    public void login(String user, String pass) {
        log.info("Attempting login");
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    //Get required field validation message
    public String getFieldError() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(fieldError)).getText();
    }

    //Get invalid error message
    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }
}
