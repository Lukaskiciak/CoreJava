package com.orangehrm.framework.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.orangehrm.framework.utils.DriverFactory;
import com.orangehrm.framework.utils.ExtentManager;
import com.orangehrm.framework.utils.ScreenshotUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static final Logger log =
            LogManager.getLogger(TestListener.class);

    private static final ThreadLocal<ExtentTest> extentTest =
            new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {

        String name = result.getMethod().getMethodName();

        log.info("START {}", name);

        ExtentTest test =
                ExtentManager.getInstance().createTest(
                        name,
                        result.getMethod().getDescription()
                );

        test.assignCategory(result.getMethod().getGroups());

        extentTest.set(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        log.info("PASS {}", result.getMethod().getMethodName());

        extentTest.get().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        String name = result.getMethod().getMethodName();

        log.error(
                "FAIL {} : {}",
                name,
                result.getThrowable().getMessage()
        );

        WebDriver driver = DriverFactory.getDriver();

        if (driver == null) {

            extentTest.get().fail(result.getThrowable());

            return;
        }

        String file =
                ScreenshotUtil.saveToFile(driver, name);

        log.info("Screenshot saved: {}", file);

        extentTest.get().fail(
                result.getThrowable(),

                MediaEntityBuilder
                        .createScreenCaptureFromBase64String(
                                ScreenshotUtil.asBase64(driver),
                                name
                        )
                        .build()
        );
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        log.warn(
                "SKIP {}",
                result.getMethod().getMethodName()
        );

        ExtentTest test = extentTest.get();

        if (test == null) {

            test = ExtentManager.getInstance()
                    .createTest(
                            result.getMethod().getMethodName()
                    );

        }

        test.skip(
                result.getThrowable() != null
                        ? result.getThrowable().getMessage()
                        : "Skipped"
        );
    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentManager.getInstance().flush();
    }
}
