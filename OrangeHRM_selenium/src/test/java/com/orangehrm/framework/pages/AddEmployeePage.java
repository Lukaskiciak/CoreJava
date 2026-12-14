package com.orangehrm.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddEmployeePage extends BasePage{
    private By addEmployeeMenu = By.xpath("//a[contains(@href, 'addEmployee')]");

    private By firstName = By.name("firstName");

    private By middleName = By.name("middleName");

    private By lastName = By.name("lastName");

    private By saveButton = By.xpath("//button[@type='submit']");

    private By successMessage = By.xpath("//p[contains(@class, 'oxd-text--toast-message')]");

    public AddEmployeePage(WebDriver driver) {
        super(driver);
    }

    public void openAddEmployee() {
        click(driver.findElement(addEmployeeMenu));
    }

    public void enterFirstName(String first) {
        enterText(driver.findElement(firstName), first);
    }

    public void enterMiddleName(String middle) {
        enterText(driver.findElement(middleName), middle);
    }

    public void enterLastName(String last) {
        enterText(driver.findElement(lastName), last);
    }

    public void clickSave() {
        click(driver.findElement(saveButton));
    }

    public String getSuccessMessage() {
        return getText(driver.findElement(successMessage));
    }

    public void addEmployee(String first, String middle, String last) {
        enterFirstName(first);
        enterMiddleName(middle);
        enterLastName(last);
        clickSave();
    }
}
