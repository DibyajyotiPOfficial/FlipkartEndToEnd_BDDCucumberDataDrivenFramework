package com.testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = {
        "src/test/resources/Features/SearchFunctionality.feature"
    },
    glue = {"com.StepDefinitions","com.hooks"},
    plugin = {
        "pretty",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    },
    tags = "@TC006",
    monochrome = true
)
public class Runner extends AbstractTestNGCucumberTests {
}
