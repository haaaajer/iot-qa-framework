package com.iot.qa.ui.steps;

import com.iot.qa.config.ConfigManager;
import com.iot.qa.ui.pages.DashboardPage;
import com.iot.qa.ui.pages.LoginPage;
import com.iot.qa.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.testng.Assert;

/**
 * Step definitions for IoT Dashboard UI tests.
 * Uses Selenium WebDriver + Cucumber/Gherkin + POM.
 */
public class IoTDashboardUiSteps {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private final ConfigManager config = ConfigManager.getInstance();

    @Before("@ui")
    public void setupDriver() {
        DriverManager.initDriver();
        loginPage = new LoginPage();
        dashboardPage = new DashboardPage();
    }

    @After("@ui")
    public void tearDownDriver() {
        DriverManager.quitDriver();
    }

    // ── Given ──────────────────────────────────────────────────

    @Given("the user navigates to the IoT dashboard login page")
    public void theUserNavigatesToLoginPage() {
        DriverManager.getDriver().get(config.get("ui.base.url"));
        System.out.println("✅ Navigated to: " + config.get("ui.base.url"));
    }

    // ── When ───────────────────────────────────────────────────

    @When("the user enters valid credentials")
    public void theUserEntersValidCredentials() {
        loginPage.login(
            config.get("ui.username"),
            config.get("ui.password")
        );
    }

    @When("the user enters username {string} and password {string}")
    public void theUserEntersCredentials(String username, String password) {
        loginPage.login(username, password);
    }

    @When("the user sorts devices by {string}")
    public void theUserSortsDevicesBy(String sortOption) {
        dashboardPage.sortBy(sortOption);
    }

    @When("the user opens the menu and clicks logout")
    public void theUserLogsOut() {
        dashboardPage.logout();
    }

    // ── Then ───────────────────────────────────────────────────

    @Then("the user should be redirected to the dashboard")
    public void theUserShouldBeRedirectedToDashboard() {
        String url = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(url.contains("inventory"),
            "❌ Not redirected to dashboard. Current URL: " + url);
        System.out.println("✅ Redirected to dashboard.");
    }

    @Then("the page title should contain {string}")
    public void thePageTitleShouldContain(String expectedTitle) {
        String actual = dashboardPage.getPageTitle();
        Assert.assertTrue(actual.contains(expectedTitle),
            "❌ Page title '" + actual + "' does not contain '" + expectedTitle + "'");
        System.out.println("✅ Page title: " + actual);
    }

    @Then("an error message should be displayed")
    public void anErrorMessageShouldBeDisplayed() {
        Assert.assertTrue(loginPage.isErrorDisplayed(), "❌ Error message not displayed.");
        System.out.println("✅ Error message is displayed.");
    }

    @Then("the error should contain {string}")
    public void theErrorShouldContain(String expectedError) {
        String actual = loginPage.getErrorMessage();
        Assert.assertTrue(actual.contains(expectedError),
            "❌ Error message '" + actual + "' does not contain '" + expectedError + "'");
    }

    @Then("the device list should contain at least {int} item")
    public void theDeviceListShouldContainAtLeast(int minCount) {
        int actual = dashboardPage.getDeviceCount();
        Assert.assertTrue(actual >= minCount,
            "❌ Expected at least " + minCount + " device(s), found " + actual);
        System.out.println("✅ Device count: " + actual);
    }

    @Then("the devices should be displayed in alphabetical order")
    public void theDevicesShouldBeInAlphabeticalOrder() {
        Assert.assertTrue(dashboardPage.isSortedAlphabetically(),
            "❌ Devices are not sorted alphabetically.");
        System.out.println("✅ Devices are sorted alphabetically.");
    }

    @Then("the user should be redirected to the login page")
    public void theUserShouldBeRedirectedToLoginPage() {
        String url = DriverManager.getDriver().getCurrentUrl();
        Assert.assertEquals(url, config.get("ui.base.url") + "/",
            "❌ Not redirected to login page. Current URL: " + url);
        System.out.println("✅ Redirected to login page.");
    }
}
