package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseClass;
import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;
import com.automation.pages.CartPage;

public class CartTest extends BaseClass {

	@Test(priority = 1, groups = "regression")
    public void verifyProductInCart() { 

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Products Page
        ProductsPage productsPage = new ProductsPage(driver);

        // Add Backpack to Cart
        productsPage.addBackpackToCart();

        // Wait to observe execution
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Open Cart
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();

        // Wait to observe Cart Page
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } 

        // Verify Product Name
        String actualProductName = cartPage.getCartProductName();

        Assert.assertEquals(
                actualProductName,
                "Sauce Labs Backpack",
                "Product not found in cart!"
        );

        System.out.println("Cart Product Verification Passed!");
    };
    
    @Test(priority = 2, groups = "regression")
    public void verifyRemoveProductFromCart() {

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Products Page
        ProductsPage productsPage = new ProductsPage(driver);

        // Verify Products Page
        Assert.assertEquals(
                productsPage.getPageTitle(),
                "Products",
                "Products page not opened after login!"
        );

        // Add Product
        productsPage.addBackpackToCart();

        // Wait for observation
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
 
        // Open Cart
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        
        // Debugging
        System.out.println("Current URL: " + driver.getCurrentUrl());

        System.out.println(
                "Cart Product Present: " + cartPage.isProductDisplayed()
        );

        // Verify Product Before Removing
        Assert.assertTrue(
                cartPage.isProductDisplayed(),
                "Product is not available in cart!"
        );

        // Remove Product
        cartPage.removeProduct();

        // Verify Product Removed
        Assert.assertFalse(
                cartPage.isProductDisplayed(),
                "Product was not removed from cart!"
        );

        System.out.println("Remove Product Test Passed!");
        
        // Verify Cart Badge is Removed After Removing Product
        Assert.assertFalse(
                cartPage.isCartBadgeDisplayed(),
                "Cart badge is still displayed after removing product!"
        );
    }
};