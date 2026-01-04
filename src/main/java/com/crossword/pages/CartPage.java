package com.crossword.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class CartPage {
    WebDriver driver;

    private By cartItemTitle = By.cssSelector(".item-container .title a");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getFirstItemName() {
        return driver.findElement(cartItemTitle).getText();
    }
}