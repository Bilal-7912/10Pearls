package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.config.ConfigReader;
import com.automation.pages.InventoryPage;
import com.automation.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Tests product listings, product detail page navigation, item details validation, and sorting.
 */
public class ProductNavigationTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeMethod(alwaysRun = true)
    public void loginBeforeProductTests() {
        inventoryPage = loginPage.loginValidUser(
                ConfigReader.get("valid.username"),
                ConfigReader.get("valid.password")
        );
        Assert.assertTrue(inventoryPage.isLoaded(), "Inventory page must be loaded before product tests.");
    }

    @Test(priority = 1, description = "Verify navigation to Sauce Labs Backpack details and validate fields")
    public void testNavigateToProductDetailsAndValidateInfo() {
        String expectedName = "Sauce Labs Backpack";
        String expectedPrice = "$29.99";
        String expectedDescription = "carry.allTheThings() with the sleek, streamlined Sly Pack "
                + "that melds uncompromising style with unequaled laptop and tablet protection.";

        ProductPage productPage = inventoryPage.openProductByName(expectedName);

        Assert.assertTrue(productPage.isLoaded(), "Product detail page should load.");
        Assert.assertEquals(productPage.getProductName(), expectedName);
        Assert.assertEquals(productPage.getProductPrice(), expectedPrice);
        Assert.assertEquals(productPage.getProductDescription(), expectedDescription);
        Assert.assertTrue(productPage.isProductImageDisplayed(), "Product image should be visible.");
        Assert.assertTrue(productPage.isAddToCartAvailable(), "Add to Cart button should indicate availability.");
    }

    @Test(priority = 2, description = "Verify adding a product from detail page and returning to inventory")
    public void testAddProductToCartAndNavigateBack() {
        String productName = "Sauce Labs Bike Light";

        ProductPage productPage = inventoryPage.openProductByName(productName);
        Assert.assertTrue(productPage.isLoaded(), "Product detail page should load.");
        Assert.assertEquals(productPage.getProductName(), productName);
        Assert.assertEquals(productPage.getProductPrice(), "$9.99");
        Assert.assertTrue(productPage.isAddToCartAvailable(), "Product should be available to add.");

        productPage.addToCart();
        Assert.assertTrue(productPage.isRemoveButtonDisplayed(), "Remove button should appear after adding.");
        Assert.assertEquals(productPage.getCartBadgeCount(), "1", "Cart badge should show 1 item.");

        InventoryPage returnedInventory = productPage.backToProducts();
        Assert.assertTrue(returnedInventory.isLoaded(), "Should return to inventory page.");
    }

    @Test(priority = 3, description = "Verify sorting dropdown orders product prices from low to high")
    public void testSortProductsByPriceLowToHigh() {
        inventoryPage.sortByValue("lohi");

        List<Double> actualPrices = inventoryPage.getAllProductPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);

        Assert.assertFalse(actualPrices.isEmpty(), "Product prices list should not be empty.");
        Assert.assertEquals(actualPrices, expectedPrices, "Prices should be sorted low to high.");
    }

    @Test(priority = 4, description = "Verify sorting dropdown orders product names Z to A")
    public void testSortProductsByNameZToA() {
        inventoryPage.sortByValue("za");

        List<String> actualNames = inventoryPage.getAllProductNames();
        List<String> expectedNames = new ArrayList<>(actualNames);
        expectedNames.sort(Collections.reverseOrder());

        Assert.assertEquals(actualNames, expectedNames, "Product names should be sorted Z to A.");
    }
}
