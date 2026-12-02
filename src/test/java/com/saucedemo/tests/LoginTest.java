package com.saucedemo.tests;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Login tests for SauceDemo.
 * Chrome is opened and closed by BaseTest, so each test only contains its steps and checks.
 */
public class LoginTest extends BaseTest {

    @Test(description = "Valid user can log in and sees the Products page")
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver);

        ProductsPage productsPage = loginPage.login(
                config.getProperty("username"),
                config.getProperty("password"));

        Assert.assertTrue(productsPage.getCurrentUrl().contains("inventory.html"),
                "User should be on the inventory page after login");
        Assert.assertEquals(productsPage.getPageTitle(), "Products");
    }

    @Test(description = "Wrong password shows an error message")
    public void invalidLoginTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(config.getProperty("username"), "wrong_password");

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service");
    }
}
