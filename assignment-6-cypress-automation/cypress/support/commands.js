import LoginPage from '../pages/LoginPage';
import InventoryPage from '../pages/InventoryPage';

// Custom command to log in to SauceDemo using LoginPage POM
Cypress.Commands.add('login', (username, password) => {
  LoginPage.visit();
  LoginPage.login(username, password);
});

// Custom command to authenticate with the default valid user from fixtures
Cypress.Commands.add('loginAsStandardUser', () => {
  cy.fixture('users').then((users) => {
    cy.login(users.validUser.username, users.validUser.password);
    InventoryPage.verifyLoaded();
  });
});

// Custom command to navigate to a specific product detail page by name
Cypress.Commands.add('navigateToProduct', (productName) => {
  InventoryPage.openProductByName(productName);
  cy.url().should('include', '/inventory-item.html');
});

// Custom command to verify the current URL contains an expected path/substring
Cypress.Commands.add('verifyUrlContains', (expectedPath) => {
  cy.url().should('include', expectedPath);
});

// Custom command to log out from the application using the sidebar menu
Cypress.Commands.add('logout', () => {
  InventoryPage.logout();
});

// Custom command to click an element safely after verifying it is visible
Cypress.Commands.add('clickVisible', (selector) => {
  cy.get(selector).should('be.visible').click();
});
