package com.choucair.definitions;

import com.choucair.steps.SelectProductStep;
import com.choucair.steps.ShoppingCartStep;
import com.choucair.steps.ValidationStep;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import org.junit.Assert;

public class ShoppingDef {

    @Steps(shared = true)
    SelectProductStep selectProductStep;

    @Steps(shared = true)
    ValidationStep validationStep;

    @Steps(shared = true)
    ShoppingCartStep shoppingCartStep;


    @When("add product to the shopping cart")
    public void add_product_to_the_shopping_cart() {
        selectProductStep.addProducts(2);
    }
    @When("click on shopping cart icon")
    public void click_on_shopping_cart_icon() {
        selectProductStep.clickShoppingCartIcon();
    }
    @Then("shopping cart page should displayed products selected")
    public void shopping_cart_page_should_displayed_products_selected() {
        validationStep.productsAreDisplayed();
    }

    @Then("application should display an empty shopping cart")
    public void application_should_display_an_empty_shopping_cart() {
        Assert.assertTrue(validationStep.verifyShoppingCartEmpty());
    }

    @When("complete order requirtments")
    public void complete_order_requirtments() {
        shoppingCartStep.clickCheckoutBtn();
        shoppingCartStep.typeFirstName("Marlejo");
        shoppingCartStep.typeLastName("Ramirez");
        shoppingCartStep.typePostalCode("630000");
        shoppingCartStep.clickContinueBtn();
        shoppingCartStep.clickFinishBtn();
    }
    @Then("application should display order completed")
    public void application_should_display_order_completed() {
        validationStep.verifyThankYouForYourOrderLbl();
    }
}
