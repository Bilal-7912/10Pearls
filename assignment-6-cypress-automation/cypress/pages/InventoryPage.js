class InventoryPage {
  elements = {
    appLogo: () => cy.get('.app_logo'),
    pageTitle: () => cy.get('[data-test="title"]'),
    burgerMenuButton: () => cy.get('#react-burger-menu-btn'),
    logoutLink: () => cy.get('[data-test="logout-sidebar-link"]'),
    shoppingCartLink: () => cy.get('[data-test="shopping-cart-link"]'),
    shoppingCartBadge: () => cy.get('[data-test="shopping-cart-badge"]'),
    sortDropdown: () => cy.get('[data-test="product-sort-container"]'),
    inventoryContainer: () => cy.get('[data-test="inventory-container"]'),
    inventoryList: () => cy.get('[data-test="inventory-list"]'),
    inventoryItems: () => cy.get('[data-test="inventory-item"]'),
    itemNames: () => cy.get('[data-test="inventory-item-name"]'),
    itemDescriptions: () => cy.get('[data-test="inventory-item-desc"]'),
    itemPrices: () => cy.get('[data-test="inventory-item-price"]'),
  };

  verifyLoaded() {
    cy.url().should('include', '/inventory.html');
    this.elements.appLogo().should('be.visible').and('have.text', 'Swag Labs');
    this.elements.pageTitle().should('be.visible').and('have.text', 'Products');
    this.elements.inventoryContainer().should('be.visible');
    this.elements.inventoryList().should('be.visible');
    this.elements.burgerMenuButton().should('be.visible');
    this.elements.shoppingCartLink().should('be.visible');
    this.elements.sortDropdown().should('be.visible');
    return this;
  }

  verifyProductCount(expectedCount) {
    this.elements.inventoryItems().should('have.length', expectedCount);
    return this;
  }

  verifyAllProductsHaveDetails() {
    this.elements.inventoryItems().each(($item) => {
      cy.wrap($item)
        .find('[data-test="inventory-item-name"]')
        .should('be.visible')
        .invoke('text')
        .should('not.be.empty');
      cy.wrap($item)
        .find('[data-test="inventory-item-desc"]')
        .should('be.visible')
        .invoke('text')
        .should('not.be.empty');
      cy.wrap($item)
        .find('[data-test="inventory-item-price"]')
        .should('be.visible')
        .invoke('text')
        .should('match', /^\$\d+\.\d{2}$/);
      cy.wrap($item).find('img').should('be.visible').and(($img) => {
        expect($img[0].naturalWidth).to.be.greaterThan(0);
      });
    });
    return this;
  }

  openProductByName(productName) {
    this.elements.itemNames().contains(productName).click();
    return this;
  }

  sortBy(optionValue) {
    this.elements.sortDropdown().select(optionValue);
    return this;
  }

  verifyPricesSortedAscending() {
    this.elements.itemPrices().then(($prices) => {
      const numericPrices = [...$prices].map((el) =>
        parseFloat(el.innerText.replace('$', ''))
      );
      const sorted = [...numericPrices].sort((a, b) => a - b);
      expect(numericPrices).to.deep.equal(sorted);
    });
    return this;
  }

  logout() {
    this.elements.burgerMenuButton().click();
    this.elements.logoutLink().should('be.visible').click();
    cy.url().should('eq', `${Cypress.config('baseUrl')}/`);
    return this;
  }
}

export default new InventoryPage();
