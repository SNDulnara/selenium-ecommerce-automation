package com.qaautomation.tests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qaautomation.base.BaseTest;
import com.qaautomation.pages.LoginPage;
import com.qaautomation.pages.ProductsPage;

public class ProductsTest extends BaseTest {

    private LoginPage loginPage;
    private ProductsPage productsPage;

    // Login before each test
    @BeforeMethod
    public void loginToApplication() {

        loginPage = new LoginPage(driver, wait);

        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        productsPage = new ProductsPage(driver, wait);
    }

    // Test 1: Verify Products page title
    @Test(priority = 1)
    public void verifyProductsPageTitle() {

        String actualTitle = productsPage.getPageTitle();

        Assert.assertEquals(
            actualTitle,
            "Products",
            "Products page title is incorrect."
        );
    }

    // Test 2: Verify all six products are displayed
    @Test(priority = 2)
    public void verifyAllProductsAreDisplayed() {

        List<String> actualProducts =
            productsPage.getAllProductNames();

        Assert.assertEquals(
            actualProducts.size(),
            6,
            "Expected six products to be displayed."
        );
    }

    // Test 3: Verify sorting by price (Low to High)
    // Test 3: Verify sorting by price (Low to High)
@Test(priority = 3)
public void verifySortingByPriceLowToHigh() {

    productsPage.sortProducts("lohi");

    List<Double> actualPrices =
        productsPage.getAllProductPrices();

    List<Double> sortedPrices =
        new ArrayList<>(actualPrices);

    Collections.sort(sortedPrices);

    Assert.assertEquals(
        actualPrices,
        sortedPrices,
        "Products are not sorted by price (Low to High)."
    );
}
}

