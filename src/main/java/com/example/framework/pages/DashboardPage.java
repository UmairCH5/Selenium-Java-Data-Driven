package com.example.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    private final WebDriver driver;
    private final By dashboardTitle = By.cssSelector("h6.oxd-text");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.findElement(dashboardTitle).getText();
    }
}
