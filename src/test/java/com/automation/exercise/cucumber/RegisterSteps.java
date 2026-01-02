package com.automation.exercise.cucumber;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterSteps {

    static String name;
    static String email;
    static String password = "Test@12345";

    @Given("the user launches the browser")
    public void theUserLaunchesTheBrowser() {

    }

    @And("the user navigates to the Automation Exercise home page")
    public void theUserNavigatesToTheAutomationExerciseHomePage() {

    }

    @Then("the home page should be visible successfully")
    public void theHomePageShouldBeVisibleSuccessfully() {

    }

    @When("the user clicks on the {string} button")
    public void theUserClicksOnTheButton(String arg0) {


    }

    @Then("the {string} section should be visible")
    public void theSectionShouldBeVisible(String arg0) {

    }

    @When("the user enters name and email address")
    public void theUserEntersNameAndEmailAddress() {

    }

    @When("the user fills account information with title, name, email, password, and date of birth")
    public void theUserFillsAccountInformationWithTitleNameEmailPasswordAndDateOfBirth() {

    }

    @And("the user selects the {string} checkbox")
    public void theUserSelectsTheCheckbox(String arg0) {

    }

    @And("the user fills address details including first name, last name, company, address, address{int}, country, state, city, zipcode, and mobile number")
    public void theUserFillsAddressDetailsIncludingFirstNameLastNameCompanyAddressAddressCountryStateCityZipcodeAndMobileNumber(int arg0) {

    }

    @Then("the {string} message should be visible")
    public void theMessageShouldBeVisible(String arg0) {

    }

    @Then("the {string} label should be visible")
    public void theLabelShouldBeVisible(String arg0) {

    }
}
