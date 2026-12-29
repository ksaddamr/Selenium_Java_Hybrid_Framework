package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.automation.base.BaseClass;
import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;

public class ProductsTest extends BaseClass {

    @Test(groups = "smoke")
    public void verifyAddProductToCart() {

        // Login 
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Products Page
        ProductsPage productsPage = new ProductsPage(driver);

        // Verify Products Page
        Assert.assertEquals(
                productsPage.getPageTitle(),
                "Products"
        );

        // Add Backpack to Cart
        productsPage.addBackpackToCart();

        System.out.println("Backpack added to cart successfully!");
        
     // Wait for 5 seconds to observe cart badge
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Verify Cart Badge Count
        Assert.assertEquals(
                productsPage.getCartBadgeCount(),
                "1",
                "Cart count is incorrect!"
        );

        System.out.println("Cart Badge Count Verified Successfully!"); 
    }
    	
    	// New Soft Assert Test
    @Test(groups = "regression")
    public void verifyProductDetailsUsingSoftAssert() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce"); 

        ProductsPage productsPage = new ProductsPage(driver);

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(
            productsPage.getPageTitle(),
            "Products"
        );

        productsPage.addBackpackToCart();

        softAssert.assertEquals(
            productsPage.getCartBadgeCount(),
            "1"
        );

        softAssert.assertAll();
    }
    
    
}