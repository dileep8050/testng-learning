
package com.testng.learning.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {

        System.out.println("BeforeMethod: Launching browser");

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/login");
    }

    @Test
    public void verifyLoginWithValidCredentials() {

        System.out.println("Test: Verifying login with valid credentials");

        // Enter username
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")))
                .sendKeys("tomsmith");

        // Enter password
        driver.findElement(By.id("password"))
                .sendKeys("SuperSecretPassword!");

        // Click login button
        driver.findElement(By.cssSelector("button[type='submit']"))
                .click();

        // Wait for successful login message
        String actualMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash"))
        ).getText();

        // Remove close symbol and extra spaces
        actualMessage = actualMessage.replace("×", "").trim();

        // Expected message
        String expectedMessage = "You logged into a secure area!";

        System.out.println("Actual Message: " + actualMessage);

        // Validate success message
        Assert.assertEquals(
                actualMessage,
                expectedMessage,
                "Login success message validation failed!"
        );

        // Validate dashboard URL
        String actualUrl = driver.getCurrentUrl();

        Assert.assertTrue(
                actualUrl.contains("/secure"),
                "User is not redirected to secure area!"
        );

        System.out.println("Login successful!");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        System.out.println("AfterMethod: Closing browser");

        if (driver != null) {
            driver.quit();
        }
    }
}
