
package com.testng.learning.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class DataProviderTest {

    private final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        System.out.println("BeforeMethod | Thread ID: "
                + Thread.currentThread().getId());

        WebDriver webDriver = new ChromeDriver();

        driver.set(webDriver);

        webDriver.manage().window().maximize();

        webDriver.get("https://the-internet.herokuapp.com/login");
    }

    @DataProvider(name = "loginData", parallel = true)
    public Object[][] getLoginData() {

        return new Object[][]{

                {
                        "tomsmith",
                        "SuperSecretPassword!",
                        "You logged into a secure area!",
                        true
                },

                {
                        "invalidUser",
                        "invalidPassword",
                        "Your username is invalid!",
                        false
                }
        };
    }

    @Test(dataProvider = "loginData",groups = {"data"})
    public void verifyLogin(
            String username,
            String password,
            String expectedMessage,
            boolean isValid) {

        WebDriver webDriver = driver.get();

        WebDriverWait wait = new WebDriverWait(
                webDriver,
                Duration.ofSeconds(15)
        );

        System.out.println(
                "Test started | Username: " + username
                        + " | Thread ID: " + Thread.currentThread().getId()
        );

        // Enter username
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("username")
        )).sendKeys(username);

        // Enter password
        webDriver.findElement(By.id("password"))
                .sendKeys(password);

        // Click login button
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[type='submit']")
        )).click();

        // Capture actual message
        String actualMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("flash")
                )
        ).getText().replace("×", "").trim();

        System.out.println("Actual Message: " + actualMessage);

        // Validate message
        Assert.assertTrue(
                actualMessage.contains(expectedMessage),
                "Login message validation failed!"
        );

        // Validate login result
        if (isValid) {

            Assert.assertTrue(
                    webDriver.getCurrentUrl().contains("/secure"),
                    "Valid login failed!"
            );

            System.out.println("Valid login successful!");

        } else {

            Assert.assertTrue(
                    webDriver.getCurrentUrl().contains("/login"),
                    "Invalid login should remain on login page!"
            );

            System.out.println("Invalid login verified!");
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        WebDriver webDriver = driver.get();

        if (webDriver != null) {

            webDriver.quit();
            driver.remove();
        }

        System.out.println(
                "AfterMethod | Thread ID: "
                        + Thread.currentThread().getId()
        );
    }
}
