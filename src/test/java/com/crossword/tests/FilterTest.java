package com.crossword.tests;

import com.crossword.base.BaseTest;
import com.crossword.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FilterTest extends BaseTest {
    @Test
    public void verifyFilterCount() {
        HomePage home = new HomePage(driver);

        // 1. Search for the product
        home.searchForProduct("games");

        // 2. Get the count displayed next to the filter (e.g., "(571)")
        String countText = home.getFilterCountText();
        String countValue = countText.replaceAll("[^0-9]", "");

        // 3. Apply the filter (Fiction/Category)
        home.applyCategoryFilter();

        // 4. Meaningful Assertions
        Assert.assertFalse(countValue.isEmpty(), "Filter count should not be empty!");

        int finalCount = Integer.parseInt(countValue);
        Assert.assertTrue(finalCount > 0, "Filter count should be greater than 0");

        System.out.println("Test Case 3: Filter Validation - Passed. Count found: " + finalCount);
    }
}