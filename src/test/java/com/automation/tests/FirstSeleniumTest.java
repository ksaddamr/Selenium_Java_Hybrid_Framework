
package com.automation.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstSeleniumTest {

    @Test
    public void launchBrowserTest() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            driver.get("https://www.saucedemo.com/");

            String actualTitle = driver.getTitle();

            System.out.println("Page Title: " + actualTitle);

            Assert.assertEquals(actualTitle, "Swag Labs",
                    "Page title validation failed!");

            System.out.println("Test Passed Successfully!");

        } finally {
            driver.quit();
        }
    }
}
