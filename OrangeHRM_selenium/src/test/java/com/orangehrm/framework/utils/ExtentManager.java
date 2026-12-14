package com.orangehrm.framework.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public final class ExtentManager {
    private static ExtentReports extent;

    private ExtentManager() {
    }

    public static synchronized ExtentReports getInstance() {

        if (extent == null) {

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(
                            "target/extent-report/index.html"
                    );

            spark.config().setDocumentTitle(
                    "OrangeHRM Automation"
            );

            spark.config().setReportName(
                    "OrangeHRM Regression Results"
            );

            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo(
                    "Application",
                    ConfigReader.get("baseUrl")
            );

            extent.setSystemInfo(
                    "Browser",
                    ConfigReader.get("browser")
            );

            extent.setSystemInfo(
                    "Headless",
                    ConfigReader.get("headless")
            );
        }

        return extent;
    }
}
