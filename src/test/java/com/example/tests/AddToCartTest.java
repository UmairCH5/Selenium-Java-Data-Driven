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
 * Test class for Add to Cart functionality
 */
public class AddToCartTest extends BaseTest {
    private static final String CSV_PATH = "src/test/resources/testdata/userdata.csv";

    @Test
    public void testAddToCart() {
        // Use the username created in signup test, or read from CSV as fallback
        String username = TestDataHelper.getCreatedUsername();
        String password = TestDataHelper.getPassword();
        
        // If no username was set, read from CSV
        if (username.equals("Usertest")) {
            CSVRecord record = CSVReader.getFirstRecord(CSV_PATH);
            username = record.get("username");
            password = record.get("password");
        }

        System.out.println("Starting Add to Cart test");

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

        // Step 2: Select first product
        homePage.clickFirstProduct();
        System.out.println("Selected first product");

        // Step 3: Add product to cart
        ProductPage productPage = new ProductPage(getDriver());
        String productName = productPage.getProductName();
        System.out.println("Product name: " + productName);

        productPage.clickAddToCart();

        // Step 4: Handle alert
        waitFor().until(ExpectedConditions.alertIsPresent());
        Alert alert = getDriver().switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert text: " + alertText);
        alert.accept();

        // Step 5: Open cart page
        homePage.clickCart();

        // Step 6: Verify product is in cart
        CartPage cartPage = new CartPage(getDriver());
        Assert.assertTrue(cartPage.isProductInCart(productName), 
            "Product '" + productName + "' should be in the cart");

        int itemCount = cartPage.getCartItemCount();
        Assert.assertTrue(itemCount > 0, "Cart should contain at least one item");
        
        System.out.println("Add to Cart test completed successfully. Items in cart: " + itemCount);
    }
}

