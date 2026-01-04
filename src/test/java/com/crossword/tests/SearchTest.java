package com.crossword.tests;

import com.crossword.base.BaseTest;
import com.crossword.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest {

    @Test
    public void verifySearchFunctionality() {
        // Initialize the Home Page
        HomePage homePage = new HomePage(driver);

        // Perform the search [cite: 12]
        homePage.searchForProduct("games");

        // Verification: Check if the title or URL contains "games" [cite: 13, 42]
        String actualTitle = driver.getTitle().toLowerCase();
        Assert.assertTrue(actualTitle.contains("games"), "Search results were not displayed correctly!");

        System.out.println("Test Case 1: Search Functionality - Passed");
    }
}