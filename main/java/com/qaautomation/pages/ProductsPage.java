package com.qaautomation.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators for Products page elements
    private By pageTitle = By.className("title");
    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");
    private By sortDropdown = By.className("product_sort_container");
    private By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private By cartIcon = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");

    // Constructor
    public ProductsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Get Products page title
    public String getPageTitle() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(pageTitle)
        ).getText();
    }

    // Get all product names
    public List<String> getAllProductNames() {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(productNames)
        );

        return driver.findElements(productNames)
                     .stream()
                     .map(element -> element.getText())
                     .toList();
    }

    // Get all product prices
    public List<Double> getAllProductPrices() {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(productPrices)
        );

        return driver.findElements(productPrices)
                     .stream()
                     .map(element -> Double.parseDouble(
                         element.getText().replace("$", "")
                     ))
                     .toList();
    }

    // Sort products
    public void sortProducts(String option) {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(sortDropdown)
        );

        Select sort = new Select(driver.findElement(sortDropdown));
        sort.selectByValue(option);
    }

    // Add Sauce Labs Backpack to cart
    public void addBackpackToCart() {

        wait.until(
            ExpectedConditions.elementToBeClickable(addBackpackButton)
        ).click();
    }

    // Get cart item count
    public String getCartItemCount() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(cartBadge)
        ).getText();
    }

    // Open shopping cart
    public void openCart() {

        // Wait until the cart icon is clickable
        wait.until(
            ExpectedConditions.elementToBeClickable(cartIcon)
        ).click();

        // Wait until the Cart page title appears
        wait.until(
            ExpectedConditions.textToBe(pageTitle, "Your Cart")
        );
    }
}
