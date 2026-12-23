package com.automation.tests;

import com.automation.base.BaseTest;
import com.automation.config.ConfigReader;
import com.automation.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Tests login failure scenarios, successful login flow, homepage UI validation, and logout.
 */
public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Verify error message for invalid credentials")
    public void testLoginWithInvalidCredentials() {
        loginPage.attemptInvalidLogin(
                ConfigReader.get("invalid.username"),
                ConfigReader.get("invalid.password")
        );

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error banner should be displayed.");
        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service"
        );
        Assert.assertFalse(
                driver.getCurrentUrl().contains("/inventory.html"),
                "User must remain on login page after invalid login."
        );
    }

    @Test(priority = 2, description = "Verify error message for locked out user")
    public void testLoginWithLockedOutUser() {
        loginPage.attemptInvalidLogin(
                ConfigReader.get("locked.username"),
                ConfigReader.get("valid.password")
        );

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error banner should be displayed.");
        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out."
        );
    }

    @Test(priority = 3, description = "Verify error message when username is empty")
    public void testLoginWithEmptyUsername() {
        loginPage.attemptInvalidLogin("", ConfigReader.get("valid.password"));

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error banner should be displayed.");
        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Username is required"
        );
    }

    @Test(priority = 4, description = "Verify error message when password is empty")
    public void testLoginWithEmptyPassword() {
        loginPage.attemptInvalidLogin(ConfigReader.get("valid.username"), "");

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error banner should be displayed.");
        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Epic sadface: Password is required"
        );
    }

    @Test(priority = 5, description = "Verify error banner can be dismissed")
    public void testDismissLoginErrorBanner() {
        loginPage.attemptInvalidLogin(
                ConfigReader.get("invalid.username"),
                ConfigReader.get("invalid.password")
        );

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error banner should initially be visible.");
        loginPage.dismissError();
        Assert.assertFalse(loginPage.isErrorDisplayed(), "Error banner should disappear after dismissing.");
    }

    @Test(priority = 6, description = "Verify valid login redirects to homepage and displays key UI elements")
    public void testValidLoginAndHomepageValidation() {
        InventoryPage inventoryPage = loginPage.loginValidUser(
                ConfigReader.get("valid.username"),
                ConfigReader.get("valid.password")
        );

        Assert.assertTrue(inventoryPage.isLoaded(), "Inventory page should load after valid login.");
        Assert.assertEquals(inventoryPage.getAppLogoText(), "Swag Labs");
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
        Assert.assertTrue(inventoryPage.isNavigationMenuDisplayed(), "Burger menu should be visible.");
        Assert.assertTrue(inventoryPage.isShoppingCartDisplayed(), "Shopping cart link should be visible.");
        Assert.assertTrue(inventoryPage.isSortDropdownDisplayed(), "Sort dropdown should be visible.");
        Assert.assertEquals(inventoryPage.getProductCount(), 6, "Expected 6 products on inventory page.");
    }

    @Test(priority = 7, description = "Verify user can log out cleanly via navigation menu")
    public void testLogoutFlow() {
        InventoryPage inventoryPage = loginPage.loginValidUser(
                ConfigReader.get("valid.username"),
                ConfigReader.get("valid.password")
        );

        Assert.assertTrue(inventoryPage.isLoaded(), "Inventory page should load.");
        loginPage = inventoryPage.logout();
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login button should reappear after logout.");
    }
}
