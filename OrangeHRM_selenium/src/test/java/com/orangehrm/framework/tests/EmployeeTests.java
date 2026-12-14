package com.orangehrm.framework.tests;

import com.orangehrm.framework.base.BaseTest;
import com.orangehrm.framework.pages.AddEmployeePage;
import com.orangehrm.framework.pages.DashboardPage;
import com.orangehrm.framework.pages.LoginPage;
import com.orangehrm.framework.utils.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EmployeeTests extends BaseTest {
    private static final Logger log = LogManager.getLogger(EmployeeTests.class);

    @Test(groups = {"regression"})
    public void addEmployeeTest() {

        // Login
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                ConfigReader.getProperty("username"),
                ConfigReader.getProperty("password")
        );

        // Open Dashboard
        DashboardPage dashboardPage =
                new DashboardPage(driver);

        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Dashboard not displayed"
        );

        // Click PIM
        dashboardPage.clickPIM();

        // Open Add Employee
        AddEmployeePage employeePage =
                new AddEmployeePage(driver);

        employeePage.openAddEmployee();

        // Add employee details
        employeePage.addEmployee(
                "John",
                "David",
                "Smith"
        );

        // Verify success message
        String message = employeePage.getSuccessMessage();

        Assert.assertTrue(
                message.contains("Successfully Saved"),
                "Employee was not saved successfully"
        );

        log.info("Add Employee Test Passed");
    }
}
