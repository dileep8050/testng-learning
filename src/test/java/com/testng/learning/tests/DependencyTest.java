
package com.testng.learning.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class DependencyTest {

    WebDriver driver;
    WebDriverWait wait;

    String firstName = "Dileep";
    String lastName = "TestNG";
    String email = "dileep.testng@gmail.com";
    String age = "30";
    String salary = "50000";
    String department = "QA Automation";

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Test 1: Navigate to Web Tables and verify page title
    @Test(groups = {"depends"})
    public void verifyPageTitle() {

        driver.get("https://demoqa.com/webtables");

        String actualTitle = driver.getTitle();

        Assert.assertEquals(actualTitle, "demosite",
                "Page title validation failed!");

        System.out.println("Test 1: Page title verified successfully");
    }

    // Test 2: Add a new record
    @Test(groups = {"depends"}, dependsOnMethods = {"verifyPageTitle"})
    public void addNewRecord() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("addNewRecordButton"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("firstName"))).sendKeys(firstName);

        driver.findElement(By.id("lastName")).sendKeys(lastName);
        driver.findElement(By.id("userEmail")).sendKeys(email);
        driver.findElement(By.id("age")).sendKeys(age);
        driver.findElement(By.id("salary")).sendKeys(salary);
        driver.findElement(By.id("department")).sendKeys(department);

        driver.findElement(By.id("submit")).click();

        System.out.println("Test 2: New record added successfully");
    }

    // Test 3: Verify the latest added record
    @Test(groups = {"depends"}, dependsOnMethods = {"addNewRecord"})
    public void verifyNewRecord() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".table tbody td:nth-child(4)")));

        boolean emailExists = driver.findElements(
                        By.cssSelector(".table tbody td:nth-child(4)"))
                .stream()
                .anyMatch(element -> element.getText().equals(email));

        Assert.assertTrue(emailExists,
                "Latest added record was not found in the Web Table!");

        System.out.println("Test 3: Latest added record verified successfully");
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
