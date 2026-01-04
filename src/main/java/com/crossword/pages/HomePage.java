package com.crossword.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    // --- Locators ---
    private By searchBar = By.name("q");
    private By sortSelector = By.className("wizzy-common-select-selector");
    private By lowToHighOption = By.xpath("//div[contains(@class, 'wizzy-common-select-option') and contains(@title, 'Price: Low to High')]");

    // Updated Filter Locators based on your wizzy-facet HTML
    // Note: Change 'Fiction' to 'Box Set' if that is the specific term you need to test
    private By filterItem = By.xpath("//li[@data-term='Fiction']");
    private By filterCheckbox = By.xpath("//li[@data-term='Fiction']//input[@type='checkbox']");
    private By filterCountText = By.xpath("//li[@data-term='Fiction']//span[@class='wizzy-facet-list-item-count']");

    private By firstProduct = By.cssSelector(".wizzy-result-product-item");
    private By priceList = By.className("wizzy-product-item-price");
    private By loaderOverlay = By.className("wizzy-search-loader"); // Common in wizzy search

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // --- Actions ---

    public void searchForProduct(String productName) {
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBar));
        searchInput.clear();
        searchInput.sendKeys(productName);
        searchInput.sendKeys(Keys.ENTER);
    }

    public void sortByPriceLowToHigh() {
        // 1. First, wait for the product list to be present (proves search is done)
        wait.until(ExpectedConditions.presenceOfElementLocated(priceList));

        // 2. Now find the Sort Selector
        WebElement selector = wait.until(ExpectedConditions.elementToBeClickable(sortSelector));

        // 3. Scroll to it to ensure it's not blocked by the header
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", selector);

        // 4. Click using JS for maximum stability
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", selector);

        // 5. Select the Low to High option
        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(lowToHighOption));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);

        waitForPageLoad();
    }

    public List<Double> getFirstTenProductPrices() {
        List<WebElement> elements = driver.findElements(priceList);
        List<Double> prices = new ArrayList<>();
        for (int i = 0; i < Math.min(10, elements.size()); i++) {
            String fullText = elements.get(i).getText();
            String firstPriceOnly = fullText.split("\\s+")[0].replaceAll("[^\\d.]", "");
            if (!firstPriceOnly.isEmpty()) {
                prices.add(Double.parseDouble(firstPriceOnly));
            }
        }
        return prices;
    }

    public void applyCategoryFilter() {
        // 1. Find the filter item (e.g., Fiction) and scroll to it
        WebElement item = wait.until(ExpectedConditions.presenceOfElementLocated(filterItem));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", item);

        // 2. Use JavaScript to click the checkbox (to bypass the checkbox-indicator overlay)
        WebElement checkbox = driver.findElement(filterCheckbox);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkbox);

        waitForPageLoad();
    }

    public String getFilterCountText() {
        // Using presenceOf instead of visibilityOf in case it's partially covered
        WebElement countElement = wait.until(ExpectedConditions.presenceOfElementLocated(filterCountText));
        return countElement.getText().trim();
    }

    public void clickFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
    }

    // A helper method to wait for the Wizzy search loader to disappear
    private void waitForPageLoad() {
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(loaderOverlay));
            Thread.sleep(2000); // Small safety buffer for DOM stability
        } catch (Exception e) {
            // If loader doesn't appear, just wait a bit
            try { Thread.sleep(3000); } catch (InterruptedException ie) {}
        }
    }
}