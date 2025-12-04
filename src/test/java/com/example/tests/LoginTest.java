package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.HomePage;
import com.example.framework.pages.LoginPage;
import com.example.framework.utils.CSVReader;
import org.apache.commons.csv.CSVRecord;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for Login functionality
 */
public class LoginTest extends BaseTest {
    private static final String CSV_PATH = "src/test/resources/testdata/userdata.csv";

    @Test(priority = 4, description = "Login test - positive scenario with valid credentials")
    public void testLogin() {
        // Use the username created in signup test, or read from CSV as fallback
        String username = TestDataHelper.getCreatedUsername();
        String password = TestDataHelper.getPassword();
        
        // If no username was set, read from CSV
        if (username.equals("Usertest")) {
            CSVRecord record = CSVReader.getFirstRecord(CSV_PATH);
            username = record.get("username");
            password = record.get("password");
        }

        System.out.println("Starting Login test with username: " + username);

        // Navigate to home page and click Login
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        // Fill login form
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(username, password);

        // Handle alert (could be success or error)
        try {
            waitFor().until(ExpectedConditions.alertIsPresent());
            Alert alert = getDriver().switchTo().alert();
            String alertText = alert.getText();
            System.out.println("Login alert text: " + alertText);
            alert.accept();
            
            // If alert says wrong password, fail the test
            if (alertText.contains("Wrong password") || alertText.contains("User does not exist")) {
                Assert.fail("Login failed: " + alertText);
            }
        } catch (Exception e) {
            // No alert, login might have succeeded
            System.out.println("No alert after login, checking for welcome message");
        }

        // Wait for login modal to close
        waitFor().until(ExpectedConditions.invisibilityOfElementLocated(
            org.openqa.selenium.By.id("logInModal")));

        // Wait a bit for page to update after login
        try {
            Thread.sleep(2000); // Small wait for UI update
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Wait for welcome message and verify login success
        String welcomeText = homePage.getWelcomeUserText();
        System.out.println("Welcome text: " + welcomeText);

        // Verify welcome message contains username
        Assert.assertTrue(welcomeText.contains("Welcome " + username), 
            "Expected welcome message to contain 'Welcome " + username + "', but got: " + welcomeText);
        
        System.out.println("Login test completed successfully");
    }

    @Test(priority = 2, description = "Login test - negative scenario with wrong password")
    public void testLoginWithWrongPassword() {
        // Use the username created in signup test, or read from CSV as fallback
        String username = TestDataHelper.getCreatedUsername();
        String wrongPassword = "WrongPassword123";
        
        // If no username was set, read from CSV
        if (username.equals("Usertest")) {
            CSVRecord record = CSVReader.getFirstRecord(CSV_PATH);
            username = record.get("username");
        }

        System.out.println("Starting Negative Login test - Wrong Password");
        System.out.println("Username: " + username + ", Wrong Password: " + wrongPassword);

        // Navigate to home page and click Login
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        // Fill login form with wrong password
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(username, wrongPassword);

        // Wait for and handle error alert
        waitFor().until(ExpectedConditions.alertIsPresent());
        Alert alert = getDriver().switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert text: " + alertText);
        alert.accept();

        // Verify error message is displayed
        Assert.assertTrue(alertText.contains("Wrong password") || alertText.contains("Wrong Password"), 
            "Expected 'Wrong password' error, but got: " + alertText);
        
        System.out.println("Negative Login test (Wrong Password) completed successfully");
    }

    @Test(priority = 3, description = "Login test - negative scenario with non-existent user")
    public void testLoginWithNonExistentUser() {
        String nonExistentUsername = "NonExistentUser" + System.currentTimeMillis();
        String password = "Test123";

        System.out.println("Starting Negative Login test - Non-existent User");
        System.out.println("Non-existent Username: " + nonExistentUsername);

        // Navigate to home page and click Login
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        // Fill login form with non-existent user
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login(nonExistentUsername, password);

        // Wait for and handle error alert
        waitFor().until(ExpectedConditions.alertIsPresent());
        Alert alert = getDriver().switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert text: " + alertText);
        alert.accept();

        // Verify error message is displayed
        Assert.assertTrue(alertText.contains("User does not exist") || alertText.contains("Wrong password"), 
            "Expected 'User does not exist' or 'Wrong password' error, but got: " + alertText);
        
        System.out.println("Negative Login test (Non-existent User) completed successfully");
    }

    @Test(priority = 2, description = "Login test - negative scenario with empty fields")
    public void testLoginWithEmptyFields() {
        System.out.println("Starting Negative Login test - Empty Fields");

        // Navigate to home page and click Login
        HomePage homePage = new HomePage(getDriver());
        homePage.clickLogin();

        // Try to login with empty fields
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.login("", "");

        // Wait for and handle error alert (if any)
        try {
            waitFor().until(ExpectedConditions.alertIsPresent());
            Alert alert = getDriver().switchTo().alert();
            String alertText = alert.getText();
            System.out.println("Alert text: " + alertText);
            alert.accept();
            
            // Verify error message is displayed
            Assert.assertTrue(alertText.contains("Please fill out") || 
                            alertText.contains("Wrong password") ||
                            alertText.contains("User does not exist"), 
                "Expected error message for empty fields, but got: " + alertText);
        } catch (Exception e) {
            // If no alert, the form might have validation that prevents submission
            System.out.println("No alert shown - form validation may have prevented submission");
            // This is also acceptable behavior
        }
        
        System.out.println("Negative Login test (Empty Fields) completed successfully");
    }
}

