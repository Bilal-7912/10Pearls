# Assignment No. 7 – Selenium Automation

UI test automation framework for **SauceDemo** (`https://www.saucedemo.com/`) built with **Java**, **Selenium WebDriver 4**, **TestNG**, and **Maven**, following the **Page Object Model (POM)** design pattern.

## Project Structure

```text
assignment-7-selenium-automation/
├── pom.xml
├── testng.xml
├── .gitignore
├── README.md
└── src/
    ├── main/java/com/automation/
    │   ├── config/
    │   │   └── ConfigReader.java          # Loads config.properties with -D overrides
    │   ├── pages/
    │   │   ├── BasePage.java              # Base POM class with shared actions
    │   │   ├── LoginPage.java             # Login page locators & methods
    │   │   ├── InventoryPage.java         # Homepage / inventory locators & methods
    │   │   └── ProductPage.java           # Product detail page locators & methods
    │   └── utils/
    │       ├── DriverFactory.java         # Creates Chrome/Edge/Firefox WebDriver (Selenium Manager)
    │       └── ElementActions.java        # Reusable custom commands (wait, click, type, dropdown)
    └── test/
        ├── java/com/automation/
        │   ├── base/
        │   │   └── BaseTest.java          # TestNG @BeforeMethod / @AfterMethod setup & teardown
        │   └── tests/
        │       ├── LoginTest.java         # Invalid/valid login, homepage validation & logout
        │       └── ProductNavigationTest.java # Product details, availability, cart & sorting
        └── resources/
            └── config.properties          # Base URL, browser, timeouts & test credentials
```

## Covered Scenarios

- **Login Failure Scenarios (`LoginTest`)**
  - Invalid username and password
  - Locked-out user
  - Empty username
  - Empty password
  - Dismissing the error banner
- **Login Success & Homepage Validation (`LoginTest`)**
  - Redirect to `/inventory.html`
  - Validation of Swag Labs logo, `Products` title, burger/navigation menu, shopping cart link, sort dropdown, and 6-product grid
  - Clean logout flow via sidebar navigation menu
- **Product Navigation & Validation (`ProductNavigationTest`)**
  - Navigation to product detail pages
  - Validation of product name, price, description, image visibility, and availability (`Add to cart` enabled)
  - Adding product to cart, verifying cart badge count, and returning to inventory
  - Sorting dropdown verification (price low-to-high and name Z-to-A)

## Reusable Custom Commands (`ElementActions.java`)

- `waitForVisible(locator)`, `waitForClickable(locator)`, `waitForAllVisible(locator)`, `waitForInvisible(locator)`, `waitForUrlContains(partialUrl)`
- `click(locator)`, `type(locator, text)`, `getText(locator)`
- `isDisplayed(locator)`, `isEnabled(locator)`
- `selectByVisibleText(locator, text)`, `selectByValue(locator, value)`, `selectByIndex(locator, index)`
- `scrollIntoView(locator)`, `getCurrentUrl()`

## Prerequisites

- **Java JDK 17+** (`java -version`)
- **Apache Maven 3.8+** (`mvn -version`)
- **Google Chrome** (default), Microsoft Edge, or Mozilla Firefox
- Internet access (Selenium 4's built-in **Selenium Manager** downloads the matching browser driver automatically)

## How to Run Tests

```bash
# Run the full TestNG suite in Chrome
mvn clean test

# Run headlessly (great for CI pipelines)
mvn clean test -Dheadless=true

# Switch browser to Edge or Firefox
mvn clean test -Dbrowser=edge
mvn clean test -Dbrowser=firefox -Dheadless=true

# Run a single test class
mvn test -Dtest=LoginTest
mvn test -Dtest=ProductNavigationTest
```

After execution, TestNG/Surefire reports are generated under `target/surefire-reports/`.
