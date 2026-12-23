class ProductPage {
  elements = {
    productName: () => cy.get('[data-test="inventory-item-name"]'),
    productDescription: () => cy.get('[data-test="inventory-item-desc"]'),
    productPrice: () => cy.get('[data-test="inventory-item-price"]'),
    productImage: () => cy.get('.inventory_details_img'),
    addToCartButton: () => cy.get('[data-test="add-to-cart"]'),
    removeButton: () => cy.get('[data-test="remove"]'),
    backToProductsButton: () => cy.get('[data-test="back-to-products"]'),
    shoppingCartBadge: () => cy.get('[data-test="shopping-cart-badge"]'),
  };

  verifyLoaded() {
    cy.url().should('include', '/inventory-item.html');
    this.elements.productName().should('be.visible');
    this.elements.productDescription().should('be.visible');
    this.elements.productPrice().should('be.visible');
    this.elements.productImage().should('be.visible').and(($img) => {
      expect($img[0].naturalWidth).to.be.greaterThan(0);
    });
    this.elements.backToProductsButton().should('be.visible');
    return this;
  }

  verifyDetails({ name, price, description }) {
    this.elements.productName().should('have.text', name);
    this.elements.productPrice().should('have.text', price);
    if (description) {
      this.elements.productDescription().should('have.text', description);
    }
    return this;
  }

  addToCart() {
    this.elements.addToCartButton().should('be.visible').click();
    this.elements.removeButton().should('be.visible');
    return this;
  }

  verifyCartBadgeCount(count) {
    this.elements
      .shoppingCartBadge()
      .should('be.visible')
      .and('have.text', String(count));
    return this;
  }

  backToProducts() {
    this.elements.backToProductsButton().click();
    cy.url().should('include', '/inventory.html');
    return this;
  }
}

export default new ProductPage();
