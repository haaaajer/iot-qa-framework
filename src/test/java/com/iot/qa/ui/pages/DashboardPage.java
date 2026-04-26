package com.iot.qa.ui.pages;

import com.iot.qa.utils.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object Model – IoT Dashboard / Inventory Page
 */
public class DashboardPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ── Locators ──────────────────────────────────────────────
    private final By pageTitle      = By.cssSelector(".title");
    private final By deviceItems    = By.cssSelector(".inventory_item");
    private final By deviceNames    = By.cssSelector(".inventory_item_name");
    private final By sortDropdown   = By.cssSelector("[data-test='product-sort-container']");
    private final By menuButton     = By.id("react-burger-menu-btn");
    private final By logoutLink     = By.id("logout_sidebar_link");

    public DashboardPage() {
        this.driver = DriverManager.getDriver();
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ── Actions ───────────────────────────────────────────────

    public String getPageTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public int getDeviceCount() {
        return driver.findElements(deviceItems).size();
    }

    public void sortBy(String option) {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        new Select(dropdown).selectByVisibleText(option);
    }

    public List<String> getDeviceNames() {
        return driver.findElements(deviceNames)
            .stream()
            .map(WebElement::getText)
            .collect(Collectors.toList());
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    // ── Assertion Helpers ─────────────────────────────────────

    public boolean isSortedAlphabetically() {
        List<String> names = getDeviceNames();
        List<String> sorted = names.stream().sorted().collect(Collectors.toList());
        return names.equals(sorted);
    }
}
