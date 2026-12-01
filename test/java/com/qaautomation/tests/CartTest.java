package com.qaautomation.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qaautomation.base.BaseTest;
import com.qaautomation.pages.CartPage;
import com.qaautomation.pages.LoginPage;
import com.qaautomation.pages.ProductsPage;

public class CartTest extends BaseTest {

    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;

    // Login before each test
    @BeforeMethod
    public void loginToApplication() {

        loginPage = new LoginPage(driver, wait);

        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        productsPage = new ProductsPage(driver, wait);
    }

    // Test 1: Verify product can be added to cart
    @Test(priority = 1)
    public void verifyProductCanBeAddedToCart() {

        // Add backpack to cart
        productsPage.addBackpackToCart();

        // Verify cart badge displays 1
        String cartCount = productsPage.getCartItemCount();

        Assert.assertEquals(
            cartCount,
            "1",
            "Cart badge should display 1 after adding a product."
        );
    }

    // Test 2: Verify product is displayed in cart
    @Test(priority = 2)
    public void verifyProductIsDisplayedInCart() {

        // Add backpack to cart
        productsPage.addBackpackToCart();

        // Open shopping cart
        productsPage.openCart();

        // Create CartPage object
        cartPage = new CartPage(driver, wait);

        // Verify cart page title
        Assert.assertEquals(
            cartPage.getCartTitle(),
            "Your Cart",
            "Shopping cart page was not displayed."
        );

        // Verify product name
        List<String> cartProducts =
            cartPage.getCartProductNames();

        Assert.assertTrue(
            cartProducts.contains("Sauce Labs Backpack"),
            "Sauce Labs Backpack was not found in the cart."
        );
    }

    // Test 3: Verify product can be removed from cart
    @Test(priority = 3)
    public void verifyProductCanBeRemovedFromCart() {

        // Add backpack to cart
        productsPage.addBackpackToCart();

        // Open shopping cart
        productsPage.openCart();

        // Create CartPage object
        cartPage = new CartPage(driver, wait);

        // Remove backpack
        cartPage.removeBackpack();

        // Verify cart is empty
        int remainingItems = cartPage.getCartItemCount();

        Assert.assertEquals(
            remainingItems,
            0,
            "Cart should be empty after removing the product."
        );
    }
}

