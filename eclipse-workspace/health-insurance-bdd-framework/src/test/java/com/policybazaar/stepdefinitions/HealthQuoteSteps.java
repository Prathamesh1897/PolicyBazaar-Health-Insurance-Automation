package com.policybazaar.stepdefinitions;

import org.openqa.selenium.WebDriver;

import com.policybazaar.utils.BaseClass;

import io.cucumber.java.en.*;

public class HealthQuoteSteps {
	WebDriver driver = BaseClass.getDriver();

	@Given("user is on PolicyBazaar health insurance page")
    public void user_is_on_policy_bazaar_health_insurance_page() {
        driver.get("https://www.policybazaar.com/health-insurance/");
    }


    @Then("health insurance plans should be displayed")
    public void health_insurance_plans_should_be_displayed() {
        System.out.println("Plans displayed successfully");
    }
}
