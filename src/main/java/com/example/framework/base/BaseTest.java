package com.example.framework.base;

import com.example.framework.config.ConfigManager;
import com.example.framework.drivers.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.nio.file.Path;
import java.time.Duration;

public abstract class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        ConfigManager.load();
        DriverFactory.initDriver();
        WebDriver driver = DriverFactory.getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigManager.getImplicitWaitSeconds()));
        driver.get(ConfigManager.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (!result.isSuccess() && ConfigManager.isScreenshotOnFailure()) {
            ScreenshotUtils.capture(result.getMethod().getMethodName());
        }
        DriverFactory.quitDriver();
    }

    protected WebDriver getDriver() {
        return DriverFactory.getDriver();
    }

    protected WebDriverWait waitFor() {
        return new WebDriverWait(getDriver(), Duration.ofSeconds(ConfigManager.getTimeoutSeconds()));
    }

    private static class ScreenshotUtils {
        private ScreenshotUtils() {}

        static void capture(String name) {
            try {
                var driver = DriverFactory.getDriver();
                var screenshot = ((org.openqa.selenium.TakesScreenshot) driver).getScreenshotAs(org.openqa.selenium.OutputType.BYTES);
                Path out = Path.of("target", "screenshots", name + ".png");
                java.nio.file.Files.createDirectories(out.getParent());
                java.nio.file.Files.write(out, screenshot);
            } catch (Exception ignored) {
                // logging can be added via SLF4J
            }
        }
    }
}
