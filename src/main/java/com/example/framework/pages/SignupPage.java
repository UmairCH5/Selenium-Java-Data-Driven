package com.example.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Model for Demoblaze Sign Up Page
 */
public class SignupPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By usernameField = By.id("sign-username");
    private final By passwordField = By.id("sign-password");
    private final By signUpButton = By.xpath("//button[contains(text(), 'Sign up')]");
    private final By signUpModal = By.id("signInModal");

    public SignupPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Wait for sign up modal to be visible
     */
    public void waitForModal() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(signUpModal));
    }

    /**
     * Enter username in sign up form
     */
    public void enterUsername(String username) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        element.clear();
        element.sendKeys(username);
    }

    /**
     * Enter password in sign up form
     */
    public void enterPassword(String password) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        element.clear();
        element.sendKeys(password);
    }

    /**
     * Click Sign Up button
     */
    public void clickSignUpButton() {
        wait.until(ExpectedConditions.elementToBeClickable(signUpButton)).click();
    }

    /**
     * Fill sign up form and submit
     */
    public void signUp(String username, String password) {
        waitForModal();
        enterUsername(username);
        enterPassword(password);
        clickSignUpButton();
    }
}

