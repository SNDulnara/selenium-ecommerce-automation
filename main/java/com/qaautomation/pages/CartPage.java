package com.qaautomation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators for Cart page elements
    private By cartTitle = By.className("title");
    private By cartItemNames = By.className("inventory_item_name");
    private By removeBackpackButton = By.id("remove-sauce-labs-backpack");
    private By cartItems = By.className("cart_item");
    private By continueShoppingButton = By.id("continue-shopping");
    private By checkoutButton = By.id("checkout");

    // Constructor
    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Get Cart page title
    public String getCartTitle() {

        wait.until(
            ExpectedConditions.textToBe(cartTitle, "Your Cart")
        );

        return driver.findElement(cartTitle).getText();
    }

    // Get all product names in the cart
    public List<String> getCartProductNames() {

        return driver.findElements(cartItemNames)
                     .stream()
                     .map(element -> element.getText())
                     .toList();
    }

    // Get number of products in the cart
    public int getCartItemCount() {

        return driver.findElements(cartItems).size();
    }

    // Remove Sauce Labs Backpack from cart
    public void removeBackpack() {

        // Make sure we are on the Cart page
        getCartTitle();

        // Wait until the Remove button is clickable
        wait.until(
            ExpectedConditions.elementToBeClickable(removeBackpackButton)
        ).click();

        // Wait until the product is removed
        wait.until(
            ExpectedConditions.numberOfElementsToBe(cartItems, 0)
        );
    }

    // Continue shopping
    public void continueShopping() {

        wait.until(
            ExpectedConditions.elementToBeClickable(continueShoppingButton)
        ).click();
    }

    // Proceed to checkout
    public void clickCheckout() {

        wait.until(
            ExpectedConditions.elementToBeClickable(checkoutButton)
        ).click();
    }
}
