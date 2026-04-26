package com.iot.qa.api.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestNG Runner – API Tests
 * Runs all API feature files tagged with @api
 */
@CucumberOptions(
    features  = "src/test/resources/features/api",
    glue      = "com.iot.qa.api.steps",
    tags      = "@api",
    plugin    = {
        "pretty",
        "html:target/cucumber-reports/api-report.html",
        "json:target/cucumber-reports/api-report.json"
    },
    monochrome = true
)
public class ApiTestRunner extends AbstractTestNGCucumberTests {
}
