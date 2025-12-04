package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.CartPage;
import com.example.framework.pages.HomePage;
import com.example.framework.pages.LoginPage;
import com.example.framework.pages.ProductPage;
import com.example.framework.utils.CSVReader;
import org.apache.commons.csv.CSVRecord;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for Remove from Cart functionality
 */
public class RemoveFromCartTest extends BaseTest {
    private static final String CSV_PATH = "src/test/resources/testdata/userdata.csv";

    @Test(priority = 6, description = "Remove from cart test - add item then remove it")
    public void testRemoveFromCart() {
        // Use the username created in signup test, or read from CSV as fallback
        String username = TestDataHelper.getCreatedUsername();
        String password = TestDataHelper.getPassword();
        
        // If no username was set, read from CSV
        if (username.equals("Usertest")) {
            CSVRecord record = CSVReader.getFirstRecord(CSV_PATH);
            username = record.get("username");
            password = record.get("password");
        }

        System.out.println("Starting Remove from Cart test");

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

        // Step 2: Add a product to cart first
        homePage.clickFirstProduct();
        ProductPage productPage = new ProductPage(getDriver());
        String productName = productPage.getProductName();
        System.out.println("Adding product to cart: " + productName);

        productPage.clickAddToCart();

        // Handle add to cart alert
        waitFor().until(ExpectedConditions.alertIsPresent());
        Alert alert = getDriver().switchTo().alert();
        alert.accept();

        // Step 3: Go to cart page
        homePage.clickCart();
        CartPage cartPage = new CartPage(getDriver());

        // Step 4: Verify item is in cart before deletion
        int initialItemCount = cartPage.getCartItemCount();
        Assert.assertTrue(initialItemCount > 0, "Cart should contain at least one item before deletion");
        System.out.println("Items in cart before deletion: " + initialItemCount);

        // Step 5: Delete the item
        cartPage.clickDeleteFirstItem();

        // Step 6: Wait for cart to update (item count should decrease or cart becomes empty)
        waitFor().until(ExpectedConditions.or(
            ExpectedConditions.numberOfElementsToBe(
                org.openqa.selenium.By.xpath("//tbody[@id='tbodyid']/tr"), 0),
            ExpectedConditions.numberOfElementsToBeLessThan(
                org.openqa.selenium.By.xpath("//tbody[@id='tbodyid']/tr"), initialItemCount)
        ));

        // Step 7: Verify item is removed from cart
        int finalItemCount = cartPage.getCartItemCount();
        System.out.println("Items in cart after deletion: " + finalItemCount);

        // Cart should be empty or have fewer items
        Assert.assertTrue(finalItemCount < initialItemCount, 
            "Cart should have fewer items after deletion. Before: " + initialItemCount + ", After: " + finalItemCount);
        
        System.out.println("Remove from Cart test completed successfully");
    }
}

