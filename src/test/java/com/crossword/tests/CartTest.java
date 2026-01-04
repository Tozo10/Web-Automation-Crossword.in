package com.crossword.tests;

import com.crossword.base.BaseTest;
import com.crossword.pages.CartPage;
import com.crossword.pages.HomePage;
import com.crossword.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
    @Test
    public void verifyAddToCart() {
        HomePage home = new HomePage(driver);
        home.searchForProduct("games");
        home.clickFirstProduct();

        ProductPage product = new ProductPage(driver);
        product.addToBag();
        product.goToCart();

        CartPage cart = new CartPage(driver);
        String itemName = cart.getFirstItemName();

        Assert.assertFalse(itemName.isEmpty(), "Cart should not be empty!");
        System.out.println("Test Case 4: Add to Cart - Passed (" + itemName + ")");
    }
}
