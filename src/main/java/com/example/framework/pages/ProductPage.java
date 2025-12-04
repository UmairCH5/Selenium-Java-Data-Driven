package com.example.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model for Demoblaze Product Page
 */
public class ProductPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By productName = By.xpath("//h2[@class='name']");
    private final By addToCartButton = By.xpath("//a[contains(text(), 'Add to cart')]");
    private final By productPrice = By.xpath("//h3[@class='price-container']");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Wait for product page to load
     */
    public void waitForPageLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productName));
    }

    /**
     * Get product name
     */
    public String getProductName() {
        waitForPageLoad();
        return driver.findElement(productName).getText();
    }

    /**
     * Get product price
     */
    public String getProductPrice() {
        waitForPageLoad();
        return driver.findElement(productPrice).getText();
    }

    /**
     * Click Add to cart button
     */
    public void clickAddToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }
}

