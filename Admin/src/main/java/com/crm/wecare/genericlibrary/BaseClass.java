package com.crm.wecare.genericlibrary;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.*;

import objectrepository.HomePage;
import objectrepository.LoginPage;

public class BaseClass {

    public static WebDriver driver;
    SeleniumUtility sutil = new SeleniumUtility();
    FileUtility f = new FileUtility();

    @BeforeSuite
    public void connectToDatabase() {
        Reporter.log("Database connected successfully", true);
    }

    @BeforeClass
    public void launchBrowser() throws IOException {
        driver = new ChromeDriver();

        sutil.maximiseBrowser(driver);
        sutil.implicitWait(driver);

        String url = f.readDataFromPropertyFile("url");
        sutil.navigate(driver, url);

        Reporter.log("Browser launched successfully", true);
    }

    @BeforeMethod
    public void loginToWeCare() throws IOException {
        String un = f.readDataFromPropertyFile("username");
        String pw = f.readDataFromPropertyFile("password");

        LoginPage lp = new LoginPage(driver);
        lp.loginToWeCare(driver, un, pw);

        Reporter.log("Logged in successfully", true);
    }

    @AfterMethod
    public void logoutFromWeCare() {
        HomePage hp = new HomePage(driver);
        hp.logout(driver);

        Reporter.log("Logged out successfully", true);
    }

    @AfterClass
    public void closeBrowser() {
        sutil.closeBrowser(driver);
        Reporter.log("Browser closed successfully", true);
    }

    @AfterSuite
    public void disconnectDatabase() {
        Reporter.log("Database disconnected successfully", true);
    }
}
