package com.automation.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Reusable custom commands / helper actions for Selenium WebDriver interactions.
 * Centralizes explicit waits, clicks, text input, dropdown handling, and assertions.
 */
public class ElementActions {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ElementActions(WebDriver driver, int timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public List<WebElement> waitForAllVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public boolean waitForUrlContains(String partialUrl) {
        return wait.until(ExpectedConditions.urlContains(partialUrl));
    }

    public void waitForInvisible(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void click(By locator) {
        WebElement element = waitForClickable(locator);
        element.click();
    }

    public void type(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator) {
        return waitForVisible(locator).getText().trim();
    }

    public boolean isDisplayed(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (TimeoutException ex) {
            return false;
        }
    }

    public boolean isEnabled(By locator) {
        return waitForVisible(locator).isEnabled();
    }

    public void selectByVisibleText(By dropdownLocator, String visibleText) {
        Select select = new Select(waitForVisible(dropdownLocator));
        select.selectByVisibleText(visibleText);
    }

    public void selectByValue(By dropdownLocator, String value) {
        Select select = new Select(waitForVisible(dropdownLocator));
        select.selectByValue(value);
    }

    public void selectByIndex(By dropdownLocator, int index) {
        Select select = new Select(waitForVisible(dropdownLocator));
        select.selectByIndex(index);
    }

    public void scrollIntoView(By locator) {
        WebElement element = waitForVisible(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element
        );
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
