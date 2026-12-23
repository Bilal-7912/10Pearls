import InventoryPage from '../pages/InventoryPage';
import ProductPage from '../pages/ProductPage';

describe('SauceDemo Product Navigation & Validation', () => {
  beforeEach(() => {
    cy.fixture('products').as('products');
    cy.loginAsStandardUser();
  });

  it('displays all inventory products with valid name, description, price, and image', function () {
    InventoryPage.verifyProductCount(this.products.expectedProductCount);
    InventoryPage.verifyAllProductsHaveDetails();
  });

  it('navigates to a product detail page and validates name, price, and description', function () {
    const { featuredProduct } = this.products;

    cy.navigateToProduct(featuredProduct.name);
    ProductPage.verifyLoaded();
    ProductPage.verifyDetails(featuredProduct);
  });

  it('adds a product from the detail page and navigates back to inventory', function () {
    const { secondaryProduct } = this.products;

    cy.navigateToProduct(secondaryProduct.name);
    ProductPage.verifyLoaded();
    ProductPage.verifyDetails(secondaryProduct);
    ProductPage.addToCart();
    ProductPage.verifyCartBadgeCount(1);
    ProductPage.backToProducts();
    InventoryPage.verifyLoaded();
  });

  it('sorts products by price low to high', function () {
    InventoryPage.sortBy(this.products.sortOptions.priceLowToHigh);
    InventoryPage.verifyPricesSortedAscending();
  });
});
