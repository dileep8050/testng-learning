
package com.testng.learning.tests;

import com.testng.learning.listeners.CustomTestListener;
import com.testng.learning.listeners.RetryAnalyzer;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(CustomTestListener.class)
public class RetryTest {

    private static int test3Attempt = 0;

    @Test
    public void test1() {
        System.out.println("Test 1 - Passed");
        Assert.assertTrue(true);
    }

    @Test
    public void test2() {
        System.out.println("Test 2 - Failed");
        Assert.fail("Intentional failure");
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void test3() {

        test3Attempt++;

        System.out.println("Test 3 - Attempt: " + test3Attempt);

        if (test3Attempt < 3) {
            Assert.fail("Intentional failure");
        }

        Assert.assertTrue(true);
    }
}
