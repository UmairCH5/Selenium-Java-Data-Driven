package com.example.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Model for Demoblaze Cart Page
 */
public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By cartTable = By.id("tbodyid");
    private final By cartItems = By.xpath("//tbody[@id='tbodyid']/tr");
    private final By deleteButton = By.xpath("//a[contains(text(), 'Delete')]");
    private final By totalPrice = By.id("totalp");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Wait for cart page to load
     */
    public void waitForPageLoad() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartTable));
    }

    /**
     * Get number of items in cart
     */
    public int getCartItemCount() {
        waitForPageLoad();
        List<WebElement> items = driver.findElements(cartItems);
        return items.size();
    }

    /**
     * Check if cart is empty
     */
    public boolean isCartEmpty() {
        waitForPageLoad();
        List<WebElement> items = driver.findElements(cartItems);
        return items.isEmpty();
    }

    /**
     * Get product names in cart
     */
    public List<String> getProductNames() {
        waitForPageLoad();
        List<WebElement> items = driver.findElements(cartItems);
        return items.stream()
                .map(item -> item.findElement(By.xpath("./td[2]")).getText())
                .toList();
    }

    /**
     * Click Delete button for first item
     */
    public void clickDeleteFirstItem() {
        waitForPageLoad();
        wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
    }

    /**
     * Check if product exists in cart
     */
    public boolean isProductInCart(String productName) {
        waitForPageLoad();
        List<String> productNames = getProductNames();
        return productNames.contains(productName);
    }

    /**
     * Get total price
     */
    public String getTotalPrice() {
        waitForPageLoad();
        try {
            return driver.findElement(totalPrice).getText();
        } catch (Exception e) {
            return "0";
        }
    }
}

