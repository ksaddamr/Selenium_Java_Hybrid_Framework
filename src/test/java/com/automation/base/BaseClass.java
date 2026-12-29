package com.automation.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.automation.utilities.DriverFactory;

public class BaseClass {

    protected WebDriver driver;

    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void setup(@Optional("chrome") String browser) {

        System.out.println("===== Before Method: Browser Opening =====");

        DriverFactory.setDriver(browser);

        driver = DriverFactory.getDriver();

        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }
    
    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        System.out.println("===== After Method: Browser Closing =====");

        if (DriverFactory.getDriver() != null) {
            DriverFactory.getDriver().quit();
            DriverFactory.removeDriver();
        }
    }
}