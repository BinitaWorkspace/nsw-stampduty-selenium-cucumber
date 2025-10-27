package com.example.nsw.steps;

import com.example.nsw.hooks.TestHooks;
import com.example.nsw.pages.StampDutyPage;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;

public class StampDutySteps {

    private final StampDutyPage page = new StampDutyPage(TestHooks.driver);

    @Given("I open the Service NSW stamp duty page")
    public void i_open_page() {
        page.openStampDutyPage();
    }

    @When("I click the Check online button")
    public void i_click_check_online() {
        page.clickCheckOnline();
    }

    @Then("I should be on the calculator page")
    public void i_should_be_on_calculator_page() {
        String url = TestHooks.driver.getCurrentUrl();
        Assertions.assertTrue(url.contains("revenue") || url.contains("calculator"),
                "Expected calculator URL, got: " + url);
    }

    @When("I select Yes and enter amount {string}")
    public void i_select_yes_and_enter(String amount) {
        page.selectYesAndEnterAmount(amount);
    }

    @And("I click the calculate button")
    public void i_click_calculate_button() {
        page.clickCalculate();
    }

  @Then("I should see a popup and assert the values")
public void i_should_see_popup() {
    page.assertCalculationModalValues();
}

}
