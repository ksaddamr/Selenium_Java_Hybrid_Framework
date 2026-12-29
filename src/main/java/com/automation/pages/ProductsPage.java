package com.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {

    private WebDriver driver;

    // Locators
    private By pageTitle = By.className("title"); 

    private By backpackAddToCart =
            By.id("add-to-cart-sauce-labs-backpack");

    private By backpackRemoveButton =
            By.id("remove-sauce-labs-backpack");
    
    private By cartBadge = By.className("shopping_cart_badge");
 
    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Get Page Title
    public String getPageTitle() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(pageTitle)
        ).getText();
    }

    // Add Product to Cart
    public void addBackpackToCart() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(backpackAddToCart)
        ).click();
    }

    // Remove Product from Cart
    public void removeBackpackFromCart() {
        driver.findElement(backpackRemoveButton).click();
    }
    
    // Shoping cart badge
    public String getCartBadgeCount() { 
        return driver.findElement(cartBadge).getText();
    }
}