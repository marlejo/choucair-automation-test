package com.choucair.definitions;

import com.choucair.steps.LoginStep;
import com.choucair.steps.ValidationStep;
import com.choucair.utilities.WebSite;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd. annotations.Steps;
import org.junit.Assert;

public class LoginDef {

    @Steps(shared = true)
    WebSite url;

    @Steps(shared = true)
    LoginStep loginStep;

    @Steps(shared = true)
    ValidationStep validationStep;

    @Given("user navigates to webpage")
    public void user_navigates_to_webpage() {
        url.navigate("https://www.saucedemo.com/v1/index.html");
    }
    @When("type valid credentials")
    public void type_valid_credentials() {
        loginStep.typeUsername("standard_user");
        loginStep.typePassword("secret_sauce");
        loginStep.clickLogin();
    }
    @Then("application should display product page")
    public void application_should_display_product_page() {
        Assert.assertTrue(validationStep.productLabelVisible());
    }

    @When("type invalid credentials")
    public void type_invalid_credentials() {
        loginStep.typeUsername("standard_user");
        loginStep.typePassword("123456");
        loginStep.clickLogin();
    }
    @Then("application should display error message")
    public void application_should_display_error_message() {
        Assert.assertTrue(validationStep.loginErrorMessageVisible());
    }
}
