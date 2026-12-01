
package com.qaautomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Checkout Information page locators
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By cancelButton = By.id("cancel");
    private By errorMessage = By.cssSelector("[data-test='error']");

    // Checkout Overview page locators
    private By overviewProductName = By.className("inventory_item_name");
    private By overviewProductPrice = By.className("inventory_item_price");
    private By overviewProductQuantity = By.className("cart_quantity");

    private By finishButton = By.id("finish");
    private By itemTotal = By.className("summary_subtotal_label");
    private By taxAmount = By.className("summary_tax_label");
    private By totalAmount = By.className("summary_total_label");

    // Order Confirmation page locator
    private By completeHeader = By.className("complete-header");

    public CheckoutPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Enter customer information
    public void enterFirstName(String firstName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField))
            .sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameField))
            .sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(postalCodeField))
            .sendKeys(postalCode);
    }

    public void enterCustomerInformation(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    // Continue to checkout overview
    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    // Get checkout validation error
    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage))
                   .getText();
    }

    // Get product details from checkout overview
    public String getOverviewProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(overviewProductName))
                   .getText();
    }

    public String getOverviewProductPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(overviewProductPrice))
                   .getText();
    }

    public String getOverviewProductQuantity() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(overviewProductQuantity))
                   .getText();
    }

    // Get order price details
    public String getItemTotal() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(itemTotal))
                   .getText();
    }

    public String getTaxAmount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(taxAmount))
                   .getText();
    }

    public String getTotalAmount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalAmount))
                   .getText();
    }

    // Finish order
    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }

    // Get order confirmation message
    public String getConfirmationMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(completeHeader))
                   .getText();
    }
}
