package com.automation.base;

import com.automation.config.ConfigReader;
import com.automation.pages.LoginPage;
import com.automation.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base TestNG test class managing WebDriver lifecycle for every test method.
 */
public abstract class BaseTest {

    protected WebDriver driver;
    protected LoginPage loginPage;
    protected String baseUrl;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        baseUrl = ConfigReader.get("base.url");
        driver = DriverFactory.createDriver();
        loginPage = new LoginPage(driver).open(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
