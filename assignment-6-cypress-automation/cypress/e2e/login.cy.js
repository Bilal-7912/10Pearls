import LoginPage from '../pages/LoginPage';
import InventoryPage from '../pages/InventoryPage';

describe('SauceDemo Login Flows', () => {
  beforeEach(() => {
    cy.fixture('users').as('users');
    LoginPage.visit();
  });

  context('Login Failure Scenarios', () => {
    it('shows an error message for invalid credentials', function () {
      LoginPage.login(
        this.users.invalidUser.username,
        this.users.invalidUser.password
      );
      LoginPage.verifyErrorMessage(this.users.errorMessages.invalidCredentials);
      cy.verifyUrlContains('/');
    });

    it('shows an error message for a locked out user', function () {
      LoginPage.login(
        this.users.lockedOutUser.username,
        this.users.lockedOutUser.password
      );
      LoginPage.verifyErrorMessage(this.users.errorMessages.lockedOut);
    });

    it('shows an error message when username is missing', function () {
      LoginPage.login('', this.users.validUser.password);
      LoginPage.verifyErrorMessage(this.users.errorMessages.usernameRequired);
    });

    it('shows an error message when password is missing', function () {
      LoginPage.login(this.users.validUser.username, '');
      LoginPage.verifyErrorMessage(this.users.errorMessages.passwordRequired);
    });

    it('allows dismissing the login error banner', function () {
      LoginPage.login(
        this.users.invalidUser.username,
        this.users.invalidUser.password
      );
      LoginPage.verifyErrorMessage(this.users.errorMessages.invalidCredentials);
      LoginPage.dismissError();
    });
  });

  context('Successful Login & Homepage Validation', () => {
    it('redirects to inventory page and displays key UI components', function () {
      cy.login(this.users.validUser.username, this.users.validUser.password);
      InventoryPage.verifyLoaded();
      InventoryPage.verifyProductCount(6);
    });

    it('allows the logged-in user to log out cleanly', function () {
      cy.login(this.users.validUser.username, this.users.validUser.password);
      InventoryPage.verifyLoaded();
      cy.logout();
      LoginPage.elements.loginButton().should('be.visible');
    });
  });
});
