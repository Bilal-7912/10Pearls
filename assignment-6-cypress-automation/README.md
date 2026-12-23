# Assignment No. 6 – Cypress Automation

End-to-end UI test automation framework for **SauceDemo** (`https://www.saucedemo.com/`) built with **Cypress**, implementing the **Page Object Model (POM)** design pattern, fixtures, and reusable custom commands.

## Project Structure

```text
assignment-6-cypress-automation/
├── cypress/
│   ├── e2e/
│   │   ├── login.cy.js           # Negative login, valid login, homepage & logout tests
│   │   └── products.cy.js        # Inventory listing, product detail navigation & sorting tests
│   ├── fixtures/
│   │   ├── users.json            # Credentials and expected error messages
│   │   └── products.json         # Expected product details and sort options
│   ├── pages/
│   │   ├── LoginPage.js          # Login page locators & actions (POM)
│   │   ├── InventoryPage.js      # Inventory/homepage locators & actions (POM)
│   │   └── ProductPage.js        # Product detail page locators & actions (POM)
│   └── support/
│       ├── commands.js           # Custom Cypress commands (login, navigate, logout, etc.)
│       └── e2e.js                # Global support entry point
├── cypress.config.js
├── package.json
├── .gitignore
└── README.md
```

## Covered Scenarios

- **Login Failure Scenarios**
  - Invalid username & password error validation
  - Locked-out user error validation
  - Empty username validation
  - Empty password validation
  - Dismissing error banner
- **Login Success & Homepage Validation**
  - Valid login redirect to `/inventory.html`
  - Verification of header logo, page title, burger menu, shopping cart icon, sort dropdown, and product grid
  - Clean logout via sidebar menu
- **Product Navigation & Validation**
  - Verify all 6 inventory items have visible name, description, formatted price, and loaded image
  - Open product detail pages and validate exact name, price, description, and image
  - Add item to cart from detail page, check badge count, and navigate back to products
  - Sort products by price (low to high) and assert numeric ordering

## Custom Commands (`cypress/support/commands.js`)

- `cy.login(username, password)` — navigates to SauceDemo and submits credentials via `LoginPage`
- `cy.loginAsStandardUser()` — logs in with fixture credentials and confirms the inventory page loaded
- `cy.navigateToProduct(productName)` — opens the specified product detail page and validates URL
- `cy.verifyUrlContains(expectedPath)` — asserts the active URL contains a path/substring
- `cy.logout()` — logs out using the burger sidebar menu
- `cy.clickVisible(selector)` — waits for visibility before clicking an element

## Prerequisites

- **Node.js** 18+ (LTS recommended)
- **npm** 9+
- Internet access to reach `https://www.saucedemo.com/`

## Setup & Execution

```bash
# Install dependencies (downloads Cypress binary)
npm install

# Open the interactive Cypress Test Runner
npm run cy:open

# Run all tests headlessly
npm run cy:run

# Run in Chrome (headless or headed)
npm run cy:run:chrome
npm run cy:run:headed

# Run an individual spec
npm run cy:run:login
npm run cy:run:products
```
