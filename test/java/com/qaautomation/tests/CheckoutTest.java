package com.qaautomation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qaautomation.base.BaseTest;
import com.qaautomation.pages.CartPage;
import com.qaautomation.pages.CheckoutPage;
import com.qaautomation.pages.LoginPage;
import com.qaautomation.pages.ProductsPage;

public class CheckoutTest extends BaseTest {

    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void loginToApplication() {

        // Login to SauceDemo
        loginPage = new LoginPage(driver, wait);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Initialize Products page
        productsPage = new ProductsPage(driver, wait);
    }

    

private void navigateToCheckout() {

    productsPage.addBackpackToCart();

    productsPage.openCart();

    cartPage = new CartPage(driver, wait);

    cartPage.clickCheckout();

    // Wait until the checkout information page loads
    wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));

    // Initialize CheckoutPage
    checkoutPage = new CheckoutPage(driver, wait);

    // Wait until the first name field is visible
    wait.until(
        ExpectedConditions.visibilityOfElementLocated(By.id("first-name"))
    );
}

    @Test(priority = 1)
    public void verifyCheckoutInformationPageIsDisplayed() {

        navigateToCheckout();

        String actualTitle = driver.findElement(By.className("title")).getText();

        Assert.assertEquals(
            actualTitle,
            "Checkout: Your Information",
            "Checkout information page was not displayed."
        );
    }

    @Test(priority = 2)
    public void verifyValidCustomerInformation() {

        navigateToCheckout();

        // Enter valid customer information
        checkoutPage.enterCustomerInformation(
            "John",
            "Smith",
            "10001"
        );

        // Continue to checkout overview
        checkoutPage.clickContinue();

        // Wait for checkout overview page
        wait.until(
            ExpectedConditions.textToBe(
                By.className("title"),
                "Checkout: Overview"
            )
        );

        String actualTitle = driver.findElement(By.className("title")).getText();

        Assert.assertEquals(
            actualTitle,
            "Checkout: Overview",
            "Customer could not proceed to checkout overview."
        );
    }


@Test(priority = 3)
public void verifyCheckoutWithEmptyFirstName() {

    // Navigate to checkout information page
    navigateToCheckout();

    // Enter last name and postal code only
    checkoutPage.enterLastName("Smith");
    checkoutPage.enterPostalCode("10001");

    // Click Continue without entering first name
    checkoutPage.clickContinue();

    // Get the validation error message
    String actualError = checkoutPage.getErrorMessage();

    // Verify the error message
    Assert.assertEquals(
        actualError,
        "Error: First Name is required",
        "Expected first name validation error was not displayed."
    );
}


@Test(priority = 4)
public void verifySuccessfulOrderPlacement() {

    // Navigate to checkout
    navigateToCheckout();

    // Enter customer information
    checkoutPage.enterCustomerInformation("John", "Smith", "10001");

    // Continue to checkout overview
    checkoutPage.clickContinue();

    // Verify checkout overview page
    wait.until(ExpectedConditions.textToBe(
        By.className("title"), "Checkout: Overview"
    ));

    // Verify order total is displayed
    String actualTotal = checkoutPage.getTotalAmount();

    Assert.assertTrue(
        actualTotal.contains("Total: $"),
        "Order total was not displayed correctly."
    );

    // Finish the order
    checkoutPage.clickFinish();

    // Verify successful order confirmation
    String confirmationMessage = checkoutPage.getConfirmationMessage();

    Assert.assertEquals(
        confirmationMessage,
        "Thank you for your order!",
        "Order confirmation message was incorrect."
    );
}


@Test(priority = 5)
public void verifyProductDetailsInCheckoutOverview() {

    // Navigate to checkout
    navigateToCheckout();

    // Enter customer information
    checkoutPage.enterCustomerInformation("John", "Smith", "10001");

    // Continue to checkout overview
    checkoutPage.clickContinue();

    wait.until(ExpectedConditions.textToBe(
        By.className("title"), "Checkout: Overview"
    ));

    // Verify product name
    Assert.assertEquals(
        checkoutPage.getOverviewProductName(),
        "Sauce Labs Backpack",
        "Incorrect product name displayed."
    );

    // Verify product price
    Assert.assertEquals(
        checkoutPage.getOverviewProductPrice(),
        "$29.99",
        "Incorrect product price displayed."
    );

    // Verify product quantity
    Assert.assertEquals(
        checkoutPage.getOverviewProductQuantity(),
        "1",
        "Incorrect product quantity displayed."
    );
}


}
