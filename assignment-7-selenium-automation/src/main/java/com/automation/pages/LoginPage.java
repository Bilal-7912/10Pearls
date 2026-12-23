package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the SauceDemo Login page.
 */
public class LoginPage extends BasePage {

    private final By loginLogo = By.className("login_logo");
    private final By usernameInput = By.cssSelector("[data-test='username']");
    private final By passwordInput = By.cssSelector("[data-test='password']");
    private final By loginButton = By.cssSelector("[data-test='login-button']");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    private final By errorDismissButton = By.cssSelector("[data-test='error-button']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open(String baseUrl) {
        driver.get(baseUrl);
        actions.waitForVisible(loginLogo);
        return this;
    }

    public String getLogoText() {
        return actions.getText(loginLogo);
    }

    public LoginPage enterUsername(String username) {
        actions.type(usernameInput, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        actions.type(passwordInput, password);
        return this;
    }

    public void clickLogin() {
        actions.click(loginButton);
    }

    public InventoryPage loginValidUser(String username, String password) {
        if (!username.isEmpty()) {
            enterUsername(username);
        }
        if (!password.isEmpty()) {
            enterPassword(password);
        }
        clickLogin();
        return new InventoryPage(driver);
    }

    public LoginPage attemptInvalidLogin(String username, String password) {
        if (!username.isEmpty()) {
            enterUsername(username);
        }
        if (!password.isEmpty()) {
            enterPassword(password);
        }
        clickLogin();
        return this;
    }

    public boolean isErrorDisplayed() {
        return actions.isDisplayed(errorMessage);
    }

    public String getErrorMessage() {
        return actions.getText(errorMessage);
    }

    public void dismissError() {
        actions.click(errorDismissButton);
        actions.waitForInvisible(errorMessage);
    }

    public boolean isLoginButtonDisplayed() {
        return actions.isDisplayed(loginButton);
    }
}
