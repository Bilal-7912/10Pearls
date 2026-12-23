class LoginPage {
  elements = {
    usernameInput: () => cy.get('[data-test="username"]'),
    passwordInput: () => cy.get('[data-test="password"]'),
    loginButton: () => cy.get('[data-test="login-button"]'),
    errorMessage: () => cy.get('[data-test="error"]'),
    errorDismissButton: () => cy.get('[data-test="error-button"]'),
    loginLogo: () => cy.get('.login_logo'),
  };

  visit() {
    cy.visit('/');
    this.elements.loginLogo().should('be.visible').and('have.text', 'Swag Labs');
    return this;
  }

  enterUsername(username) {
    this.elements.usernameInput().clear().type(username);
    return this;
  }

  enterPassword(password) {
    this.elements.passwordInput().clear().type(password);
    return this;
  }

  clickLogin() {
    this.elements.loginButton().click();
    return this;
  }

  login(username, password) {
    if (username !== '') {
      this.enterUsername(username);
    }
    if (password !== '') {
      this.enterPassword(password);
    }
    this.clickLogin();
    return this;
  }

  verifyErrorMessage(expectedMessage) {
    this.elements
      .errorMessage()
      .should('be.visible')
      .and('have.text', expectedMessage);
    return this;
  }

  dismissError() {
    this.elements.errorDismissButton().click();
    this.elements.errorMessage().should('not.exist');
    return this;
  }
}

export default new LoginPage();
