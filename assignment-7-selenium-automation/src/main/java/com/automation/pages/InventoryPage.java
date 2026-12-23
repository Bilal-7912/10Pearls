package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for the SauceDemo Inventory / Homepage.
 */
public class InventoryPage extends BasePage {

    private final By appLogo = By.className("app_logo");
    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By burgerMenuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.cssSelector("[data-test='logout-sidebar-link']");
    private final By shoppingCartLink = By.cssSelector("[data-test='shopping-cart-link']");
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private final By inventoryContainer = By.cssSelector("[data-test='inventory-container']");
    private final By inventoryItems = By.cssSelector("[data-test='inventory-item']");
    private final By itemNames = By.cssSelector("[data-test='inventory-item-name']");
    private final By itemPrices = By.cssSelector("[data-test='inventory-item-price']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return actions.waitForUrlContains("/inventory.html")
                && actions.isDisplayed(inventoryContainer)
                && actions.isDisplayed(pageTitle);
    }

    public String getAppLogoText() {
        return actions.getText(appLogo);
    }

    public String getPageTitle() {
        return actions.getText(pageTitle);
    }

    public boolean isNavigationMenuDisplayed() {
        return actions.isDisplayed(burgerMenuButton);
    }

    public boolean isShoppingCartDisplayed() {
        return actions.isDisplayed(shoppingCartLink);
    }

    public boolean isSortDropdownDisplayed() {
        return actions.isDisplayed(sortDropdown);
    }

    public int getProductCount() {
        return actions.waitForAllVisible(inventoryItems).size();
    }

    public void sortByValue(String value) {
        actions.selectByValue(sortDropdown, value);
    }

    public List<Double> getAllProductPrices() {
        return actions.waitForAllVisible(itemPrices).stream()
                .map(el -> Double.parseDouble(el.getText().replace("$", "").trim()))
                .toList();
    }

    public List<String> getAllProductNames() {
        return actions.waitForAllVisible(itemNames).stream()
                .map(el -> el.getText().trim())
                .toList();
    }

    public ProductPage openProductByName(String productName) {
        List<WebElement> items = actions.waitForAllVisible(itemNames);
        for (WebElement item : items) {
            if (item.getText().trim().equalsIgnoreCase(productName)) {
                item.click();
                return new ProductPage(driver);
            }
        }
        throw new IllegalArgumentException("Product not found on inventory page: " + productName);
    }

    public LoginPage logout() {
        actions.click(burgerMenuButton);
        actions.click(logoutLink);
        actions.waitForVisible(By.cssSelector("[data-test='login-button']"));
        return new LoginPage(driver);
    }
}
