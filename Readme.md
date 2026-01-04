# Crossword.in E-Commerce Automation Suite

## 🎯 Project Objective
This repository contains a robust automated test suite developed for the [Crossword.in](https://crossword.in) e-commerce platform. The project validates core end-to-end user journeys, including product discovery, price-based sorting, category filtering, and cart management.

## 🛠 Tech Stack
* **Language:** Java 19
* **Framework:** Selenium WebDriver (4.27.0)
* **Test Runner:** TestNG
* **Build Tool:** Maven

## 🏗 Project Architecture & Design Patterns
### Page Object Model (POM)
This framework strictly adheres to the **Page Object Model (POM)** design pattern. By separating test logic from page-specific interactions, the suite achieves high maintainability and reduces code duplication.

### Project Structure Overview
* `src/main/java/com/crossword/pages`: Contains Page classes (Locators and Action methods).
* `src/test/java/com/crossword/base`: Contains the BaseTest class for driver initialization and teardown.
* `src/test/java/com/crossword/tests`: Contains TestNG test classes for each functional scenario.
* `testng.xml`: Defines the test suite configuration and execution order.
* `pom.xml`: Manages dependencies and build configurations.

## 🚀 Installation & Setup
 **Prerequisites:**
   * JDK 19 or higher.
   * Apache Maven installed.
   * Google Chrome browser.
