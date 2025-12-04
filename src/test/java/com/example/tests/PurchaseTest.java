package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.CartPage;
import com.example.framework.pages.HomePage;
import com.example.framework.pages.LoginPage;
import com.example.framework.pages.ProductPage;
import com.example.framework.utils.CSVReader;
import org.apache.commons.csv.CSVRecord;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for Purchase functionality
 */
public class PurchaseTest extends BaseTest {
    private static final String CSV_PATH = "src/test/resources/testdata/userdata.csv";

    @Test(priority = 5, description = "Purchase test - add to cart and complete purchase")
    public void testPurchase() {
        // Use the username created in signup test, or read from CSV as fallback
        String username = TestDataHelper.getCreatedUsername();
        String password = TestDataHelper.getPassword();
        
        // If no username was set, read from CSV
        if (username.equals("Usertest")) {
            CSVRecord record = CSVReader.getFirstRecord(CSV_PATH);
            username = record.get("username");
            password = record.get("password");
        }

        System.out.println("Starting Purchase test");

        // Step 1: Login first
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(username, password);

        // Handle login alert if present
        try {
            waitFor().until(ExpectedConditions.alertIsPresent());
            Alert alert = getDriver().switchTo().alert();
            alert.accept();
        } catch (Exception e) {
            // Alert might not appear, continue
        }

        // Wait for login to complete
        waitFor().until(ExpectedConditions.invisibilityOfElementLocated(
            org.openqa.selenium.By.id("logInModal")));

        // Verify login is successful
        Assert.assertTrue(homePage.isUserLoggedIn(), "User should be logged in");

        // Step 2: Add product to cart
        homePage.clickFirstProduct();
        ProductPage productPage = new ProductPage(getDriver());
        String productName = productPage.getProductName();
        System.out.println("Adding product to cart: " + productName);

        productPage.clickAddToCart();

        // Handle add to cart alert
        waitFor().until(ExpectedConditions.alertIsPresent());
        Alert alert = getDriver().switchTo().alert();
        alert.accept();

        // Step 3: Go to cart and place order
        homePage.clickCart();
        CartPage cartPage = new CartPage(getDriver());
        
        // Verify product is in cart
        Assert.assertTrue(cartPage.isProductInCart(productName), 
            "Product should be in cart before purchase");

        // Click Place Order button
        waitFor().until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[contains(text(), 'Place Order')]"))).click();

        // Step 4: Fill purchase form
        waitFor().until(ExpectedConditions.visibilityOfElementLocated(
            By.id("orderModal")));

        // Fill in purchase details
        getDriver().findElement(By.id("name")).sendKeys("Test User");
        getDriver().findElement(By.id("country")).sendKeys("USA");
        getDriver().findElement(By.id("city")).sendKeys("New York");
        getDriver().findElement(By.id("card")).sendKeys("1234567890123456");
        getDriver().findElement(By.id("month")).sendKeys("12");
        getDriver().findElement(By.id("year")).sendKeys("2025");

        // Click Purchase button
        getDriver().findElement(By.xpath("//button[contains(text(), 'Purchase')]")).click();

        // Step 5: Verify purchase success
        waitFor().until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[contains(@class, 'sweet-alert')]")));

        String successMessage = getDriver().findElement(
            By.xpath("//h2[contains(text(), 'Thank you')]")).getText();
        
        System.out.println("Purchase success message: " + successMessage);
        
        Assert.assertTrue(successMessage.contains("Thank you"), 
            "Expected purchase success message");

        // Click OK button
        getDriver().findElement(By.xpath("//button[contains(text(), 'OK')]")).click();

        System.out.println("Purchase test completed successfully");
    }
}

