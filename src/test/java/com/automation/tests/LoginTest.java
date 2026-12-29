package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseClass;
import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;

public class LoginTest extends BaseClass {

    @Test(groups = "smoke")
    public void verifyLoginTest() {   
        // Login Page Object
        LoginPage loginPage = new LoginPage(driver);
        
        // Login
        loginPage.login("standard_user", "secret_sauce");

        // Products Page Object
        ProductsPage productsPage = new ProductsPage(driver);

        // Verify URL
        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Login failed! Inventory page not opened."
        );

        // Verify Products Page Heading
        String actualTitle = productsPage.getPageTitle();

        Assert.assertEquals(
                actualTitle,
                "Products",
                "Products page title mismatch!"
        );  

        System.out.println("Login and Products Page Verification Passed!");
    }
}