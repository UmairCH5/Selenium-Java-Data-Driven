package com.example.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model for Demoblaze Home Page
 */
public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By signUpLink = By.id("signin2");
    private final By loginLink = By.id("login2");
    private final By welcomeUserText = By.id("nameofuser");
    private final By cartLink = By.id("cartur");
    private final By firstProductLink = By.xpath("(//a[@class='hrefch'])[1]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Click on Sign Up link
     */
    public void clickSignUp() {
        wait.until(ExpectedConditions.elementToBeClickable(signUpLink)).click();
    }

    /**
     * Click on Login link
     */
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    /**
     * Get welcome user text after login
     */
    public String getWelcomeUserText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeUserText));
        return driver.findElement(welcomeUserText).getText();
    }

    /**
     * Click on Cart link
     */
    public void clickCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
    }

    /**
     * Click on first product
     */
    public void clickFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProductLink)).click();
    }

    /**
     * Check if user is logged in by verifying welcome text is visible
     */
    public boolean isUserLoggedIn() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeUserText));
            return driver.findElement(welcomeUserText).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

