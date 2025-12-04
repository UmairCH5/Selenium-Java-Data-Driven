package com.example.tests;

import com.example.framework.base.BaseTest;
import com.example.framework.pages.HomePage;
import com.example.framework.pages.SignupPage;
import com.example.framework.utils.CSVReader;
import org.apache.commons.csv.CSVRecord;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for Sign Up functionality
 */
public class SignupTest extends BaseTest {
    private static final String CSV_PATH = "src/test/resources/testdata/userdata.csv";

    @Test(priority = 1, description = "Sign up test - creates new user")
    public void testSignUp() {
        // Read test data from CSV
        CSVRecord record = CSVReader.getFirstRecord(CSV_PATH);
        String baseUsername = record.get("username");
        String password = record.get("password");
        
        // Generate unique username with timestamp to avoid conflicts
        String username = baseUsername + System.currentTimeMillis();

        System.out.println("Starting Sign Up test with username: " + username);

        // Navigate to home page and click Sign Up
        HomePage homePage = new HomePage(getDriver());
        homePage.clickSignUp();

        // Fill sign up form
        SignupPage signupPage = new SignupPage(getDriver());
        signupPage.signUp(username, password);

        // Handle alert
        waitFor().until(ExpectedConditions.alertIsPresent());
        Alert alert = getDriver().switchTo().alert();
        String alertText = alert.getText();
        System.out.println("Alert text: " + alertText);
        alert.accept();

        // Verify sign up was successful
        Assert.assertTrue(alertText.contains("Sign up successful"), 
            "Expected 'Sign up successful' in alert, but got: " + alertText);
        
        // Store username for use in other tests
        TestDataHelper.setCreatedUsername(username);
        System.out.println("Successfully created user: " + username);
        System.out.println("Sign Up test completed successfully");
    }
}

