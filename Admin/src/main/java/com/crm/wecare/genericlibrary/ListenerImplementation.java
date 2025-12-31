package com.crm.wecare.genericlibrary;

import java.io.File;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.google.common.io.Files;

public class ListenerImplementation implements ITestListener {

    private ExtentReports report;
    private ExtentTest test;

    @Override
    public void onStart(ITestContext context) {

        new File("./ExtentReports").mkdirs();
        new File("./Screenshots").mkdirs();

        JavaUtility j = new JavaUtility();
        String date = j.getDateAndTime("dd-MM-yyyy_HH-mm-ss");

        ExtentSparkReporter reporter =
                new ExtentSparkReporter("./ExtentReports/WeCareReport_" + date + ".html");

        reporter.config().setDocumentTitle("WeCare Automation Report");
        reporter.config().setReportName("Execution Report");
        reporter.config().setTheme(Theme.DARK);

        report = new ExtentReports();
        report.attachReporter(reporter);

        report.setSystemInfo("OS", System.getProperty("os.name"));
        report.setSystemInfo("Browser", "Chrome");
        report.setSystemInfo("Environment", "QA");
        report.setSystemInfo("Tester", "Veena");
    }

    @Override
    public void onTestStart(ITestResult result) {
        test = report.createTest(result.getMethod().getMethodName());
        test.log(Status.INFO, "Test execution started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, "Test passed successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        test.log(Status.FAIL, result.getThrowable());

        if (BaseClass.driver != null) {
            try {
                TakesScreenshot ts = (TakesScreenshot) BaseClass.driver;
                File src = ts.getScreenshotAs(OutputType.FILE);

                JavaUtility j = new JavaUtility();
                String date = j.getDateAndTime("dd-MM-yyyy_HH-mm-ss");

                File dest = new File("./Screenshots/" +
                        result.getMethod().getMethodName() + "_" + date + ".png");

                Files.copy(src, dest);
                test.addScreenCaptureFromPath(dest.getAbsolutePath());

            } catch (Exception e) {
                test.log(Status.WARNING, "Screenshot capture failed");
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.log(Status.SKIP, "Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        report.flush();
    }
}
