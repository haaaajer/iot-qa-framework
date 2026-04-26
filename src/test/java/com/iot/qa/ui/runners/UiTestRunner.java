package com.iot.qa.ui.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestNG Runner – UI Tests
 * Runs all UI feature files tagged with @ui
 */
@CucumberOptions(
    features  = "src/test/resources/features/ui",
    glue      = "com.iot.qa.ui.steps",
    tags      = "@ui",
    plugin    = {
        "pretty",
        "html:target/cucumber-reports/ui-report.html",
        "json:target/cucumber-reports/ui-report.json"
    },
    monochrome = true
)
public class UiTestRunner extends AbstractTestNGCucumberTests {
}
