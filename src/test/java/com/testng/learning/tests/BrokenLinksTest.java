
package com.testng.learning.tests;

import com.testng.learning.listeners.CustomTestListener;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Listeners(CustomTestListener.class)
public class BrokenLinksTest {

    @Test
    public void verifyAllLinks() {

        WebDriver driver = new ChromeDriver();

        List<String> passedLinks = new ArrayList<>();
        List<String> failedLinks = new ArrayList<>();
        Set<String> allLinks = new LinkedHashSet<>();

        try {
            driver.manage().window().maximize();
            driver.get("https://demoqa.com/broken");

            List<WebElement> links = driver.findElements(By.tagName("a"));

            // Collect all HTTP and HTTPS links
            for (WebElement element : links) {

                String href = element.getAttribute("href");

                if (href != null &&
                        (href.startsWith("http://")
                                || href.startsWith("https://"))) {
                    allLinks.add(href);
                }
            }

            System.out.println("Total Links Found: " + allLinks.size());

            // Validate each link
            for (String link : allLinks) {

                HttpURLConnection connection = null;

                try {
                    connection = (HttpURLConnection)
                            new URL(link).openConnection();

                    connection.connect();

                    int responseCode = connection.getResponseCode();

                    System.out.println(
                            "URL: " + link + " | Status Code: " + responseCode);

                    if (responseCode >= 200 && responseCode < 400) {
                        passedLinks.add(link);
                    } else {
                        failedLinks.add(link);
                    }

                } catch (Exception e) {

                    failedLinks.add(link);

                    System.out.println(
                            "URL: " + link + " | Error: " + e.getMessage());

                } finally {
                    if (connection != null) {
                        connection.disconnect();
                    }
                }
            }

            // Print validation summary
            System.out.println("\n========== LINK VALIDATION SUMMARY ==========");

            System.out.println("\nPASSED LINKS: " + passedLinks.size());

            for (String link : passedLinks) {
                System.out.println("PASS: " + link);
            }

            System.out.println("\nFAILED LINKS: " + failedLinks.size());

            for (String link : failedLinks) {
                System.out.println("FAIL: " + link);
            }

            System.out.println("\n==============================================");

//            Assert.assertTrue(failedLinks.isEmpty(), "Broken links found: " + failedLinks);

        } finally {
            driver.quit();
        }
    }
}
