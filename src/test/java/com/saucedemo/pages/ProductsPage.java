package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the "Products" page that opens after a successful login.
 */
public class ProductsPage {

    private final WebDriver driver;

    private final By pageTitle = By.cssSelector("[data-test='title']");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
