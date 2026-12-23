package com.automation.pages;

import com.automation.config.ConfigReader;
import com.automation.utils.ElementActions;
import org.openqa.selenium.WebDriver;

/**
 * Base class for all Page Object Model (POM) classes.
 * Exposes shared WebDriver and reusable ElementActions commands.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final ElementActions actions;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver, ConfigReader.getInt("explicit.wait.seconds"));
    }

    public String getCurrentUrl() {
        return actions.getCurrentUrl();
    }
}
