package com.crossword.tests;

import com.crossword.base.BaseTest;
import com.crossword.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

public class SortTest extends BaseTest {

    @Test
    public void verifySortLowToHigh() {
        HomePage homePage = new HomePage(driver);

        // 1. Perform search
        homePage.searchForProduct("games");

        // 2. Apply "Price: Low to High" filter [cite: 16]
        homePage.sortByPriceLowToHigh();

        // 3. Validate sorting for first 10 items [cite: 17]
        List<Double> prices = homePage.getFirstTenProductPrices();

        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(prices.get(i) <= prices.get(i + 1),
                    "Price at index " + i + " is not less than or equal to price at index " + (i + 1));
        }

        System.out.println("Test Case 2: Sort Functionality - Passed");
    }
}