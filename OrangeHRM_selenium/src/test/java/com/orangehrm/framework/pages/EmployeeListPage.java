package com.orangehrm.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EmployeeListPage extends BasePage {
    private By employeeListMenu = By.xpath("//a[contains(@href,'viewEmployeeList')]");
    private By employeeName = By.xpath("//input[@placeholder='Type for hints...'])[1]");
    private By searchButton = By.xpath("//button[@type='submit']");
    private By resetButton = By.xpath("//button[@type='reset']");

    public EmployeeListPage(WebDriver driver) {
        super(driver);
    }

    public void openEmployeeList() {
        click(driver.findElement(employeeListMenu));
    }

    public void searchEmployee(String name) {
        enterText(driver.findElement(employeeName), name);
    }

    public void clickSearch() {
        click(driver.findElement(resetButton));
    }

    public void clickReset() {
        click(driver.findElement(resetButton));
    }
}
