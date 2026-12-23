package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the SauceDemo Product Details page.
 */
public class ProductPage extends BasePage {

    private final By productName = By.cssSelector("[data-test='inventory-item-name']");
    private final By productDescription = By.cssSelector("[data-test='inventory-item-desc']");
    private final By productPrice = By.cssSelector("[data-test='inventory-item-price']");
    private final By productImage = By.cssSelector(".inventory_details_img");
    private final By addToCartButton = By.cssSelector("[data-test='add-to-cart']");
    private final By removeButton = By.cssSelector("[data-test='remove']");
    private final By backToProductsButton = By.cssSelector("[data-test='back-to-products']");
    private final By shoppingCartBadge = By.cssSelector("[data-test='shopping-cart-badge']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return actions.waitForUrlContains("/inventory-item.html")
                && actions.isDisplayed(productName)
                && actions.isDisplayed(productPrice)
                && actions.isDisplayed(productDescription);
    }

    public String getProductName() {
        return actions.getText(productName);
    }

    public String getProductDescription() {
        return actions.getText(productDescription);
    }

    public String getProductPrice() {
        return actions.getText(productPrice);
    }

    public boolean isProductImageDisplayed() {
        return actions.isDisplayed(productImage);
    }

    public boolean isAddToCartAvailable() {
        return actions.isDisplayed(addToCartButton) && actions.isEnabled(addToCartButton);
    }

    public ProductPage addToCart() {
        actions.click(addToCartButton);
        actions.waitForVisible(removeButton);
        return this;
    }

    public boolean isRemoveButtonDisplayed() {
        return actions.isDisplayed(removeButton);
    }

    public String getCartBadgeCount() {
        return actions.getText(shoppingCartBadge);
    }

    public InventoryPage backToProducts() {
        actions.click(backToProductsButton);
        return new InventoryPage(driver);
    }
}
