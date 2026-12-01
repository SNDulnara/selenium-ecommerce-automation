package com.qaautomation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.qaautomation.base.BaseTest;
import com.qaautomation.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void verifyValidLogin() {

        // Create an object of LoginPage
        LoginPage loginPage = new LoginPage(driver, wait);

        // Enter valid username
        loginPage.enterUsername("standard_user");

        // Enter valid password
        loginPage.enterPassword("secret_sauce");

        // Click the Login button
        loginPage.clickLoginButton();

        // Wait until the Products page title is visible
        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("title")
            )
        );

        // Get the Products page title
        String actualTitle = driver.findElement(
            By.className("title")
        ).getText();

        // Verify successful login
        Assert.assertEquals(
            actualTitle,
            "Products",
            "Login failed! Products page was not displayed."
        );
    }

}
