
package com.testng.learning.tests;

import org.testng.annotations.Test;

public class GroupingTest {

    @Test(groups = {"Smoke", "Regression", "Functional"})
    public void testCase1() {
        System.out.println("TC1 | Groups: Smoke, Regression, Functional");
    }

    @Test(groups = {"Smoke", "Regression"})
    public void testCase2() {
        System.out.println("TC2 | Groups: Smoke, Regression");
    }

    @Test(groups = {"Smoke", "Functional"})
    public void testCase3() {
        System.out.println("TC3 | Groups: Smoke, Functional");
    }

    @Test(groups = {"Regression", "Functional"})
    public void testCase4() {
        System.out.println("TC4 | Groups: Regression, Functional");
    }

    @Test(groups = {"Smoke"})
    public void testCase5() {
        System.out.println("TC5 | Groups: Smoke");
    }

    @Test(groups = {"Regression"})
    public void testCase6() {
        System.out.println("TC6 | Groups: Regression");
    }

    @Test(groups = {"Functional"})
    public void testCase7() {
        System.out.println("TC7 | Groups: Functional");
    }
}
