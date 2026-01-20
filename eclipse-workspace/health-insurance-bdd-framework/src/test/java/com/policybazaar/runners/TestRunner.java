package com.policybazaar.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.policybazaar.stepdefinitions", "com.policybazaar.hooks"},
        plugin = {
                "pretty",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        }
        
)
public class TestRunner extends AbstractTestNGCucumberTests {
}

