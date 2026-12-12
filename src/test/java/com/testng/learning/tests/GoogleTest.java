
package com.testng.learning.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GoogleTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        System.out.println("BeforeMethod: Launching browser");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://google.com");
    }

    @Test
    public void verifyGoogleTitle() {

        System.out.println("Test 1: Verifying Google title");

        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle, "Google");
    }

    @Test
    public void verifyGooglePageLoads() {

        System.out.println("Test 2: Verifying Google page loads");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("google.com")
        );
    }

    @AfterMethod
    public void tearDown() {

        System.out.println("AfterMethod: Closing browser");

        if (driver != null) {
            driver.quit();
        }
    }
}
