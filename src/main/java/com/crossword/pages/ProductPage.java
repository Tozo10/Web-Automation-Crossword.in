package com.crossword.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class ProductPage {
    WebDriver driver;
    WebDriverWait wait;

    private By addToBagButton = By.cssSelector(".add-to-cart-pdp");
    private By cartIcon = By.cssSelector(".current-cart");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void addToBag() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addToBagButton));
        // Using JS click here as well to be safe
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);

        // Wait for the "Added" animation or cart update
        try { Thread.sleep(3000); } catch (InterruptedException e) {}
    }

    public void goToCart() {
        WebElement icon = wait.until(ExpectedConditions.presenceOfElementLocated(cartIcon));
        // FIX: Use JavaScript click to bypass the 'header' interception
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", icon);
    }
}