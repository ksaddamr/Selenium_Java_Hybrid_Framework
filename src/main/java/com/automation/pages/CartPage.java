
package com.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private WebDriver driver;

    // Locators
    private By cartIcon = By.className("shopping_cart_link");
    private By cartItem = By.className("inventory_item_name");
    private By removeButton = By.id("remove-sauce-labs-backpack");
    private By cartBadge = By.className("shopping_cart_badge");

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Click Cart Icon
    public void clickCartIcon() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(cartIcon)
        ).click();
    }

    // Get Cart Product Name
    public String getCartProductName() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartItem)
        ).getText();
    }

    // Remove Product
    public void removeProduct() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(removeButton)
        ).click();
    }

    // Verify Product Displayed
    public boolean isProductDisplayed() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        try {
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(cartItem)
            );
            return true;

        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    // Verify Cart Badge Displayed
    public boolean isCartBadgeDisplayed() {
        return driver.findElements(cartBadge).size() > 0;
    }

    // Verify Product Removed
    public boolean isProductRemoved() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        try {
            wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(cartItem)
            );
            return driver.findElements(cartItem).isEmpty();

        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }
}
