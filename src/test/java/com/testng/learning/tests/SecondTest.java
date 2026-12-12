
package com.testng.learning.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class SecondTest {

    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        actions = new Actions(driver);

        driver.get("https://demoqa.com/menu");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("nav")
        ));
    }

    @Test
    public void verifySubSubItem2() {

        System.out.println("SecondTest Thread ID: "
                + Thread.currentThread().getId());

        // Hover over Main Item 2
        WebElement mainItem2 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[text()='Main Item 2']")
                )
        );

        actions.moveToElement(mainItem2).perform();

        // Locate SUB SUB LIST
        By subSubListLocator = By.xpath(
                "//a[contains(text(),'SUB SUB LIST')]"
        );

        WebElement subSubList = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        subSubListLocator
                )
        );

        // Hover over SUB SUB LIST
        actions.moveToElement(subSubList).perform();

        // Locate Sub Sub Item 2
        WebElement item2 = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[contains(text(),'Sub Sub Item 2')]")
                )
        );

        String actualText = item2.getText().trim();

        System.out.println("Actual Text: " + actualText);

        Assert.assertEquals(
                actualText,
                "Sub Sub Item 2"
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
