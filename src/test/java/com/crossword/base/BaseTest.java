package com.crossword.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

public class BaseTest {
    // This is your "Remote Control" for the browser
    protected WebDriver driver;

    @BeforeMethod // This tells TestNG to run this BEFORE every test case
    public void setUp() {
        // This line automatically downloads the correct Chrome driver for you
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // Wait up to 10 seconds for elements to appear before failing
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // Navigate to the website
        driver.get("https://www.crossword.in");
    }

    @AfterMethod // This tells TestNG to run this AFTER every test case
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // Closes the browser
        }
    }
}