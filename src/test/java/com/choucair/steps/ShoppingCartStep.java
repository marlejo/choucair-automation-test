package com.choucair.steps;

import com.choucair.pages.ShoppingCartPage;
import io.cucumber.java.ar.اذاً;
import net.serenitybdd.annotations.Step;

public class ShoppingCartStep extends ShoppingCartPage {

    @Step("Click on checkout button")
    public void clickCheckoutBtn(){
        checkout_btn.click();
    }

    @Step("Type first name")
    public void typeFirstName(String firstname){
        firstname_input.sendKeys(firstname);
    }

    @Step("Type last name")
    public void typeLastName(String lastname){
        lastname_input.sendKeys(lastname);
    }

    @Step("Type postal code")
    public void typePostalCode(String postalcode){
        postalcode_input.sendKeys(postalcode);
    }

    @Step("Click continue button")
    public void clickContinueBtn(){
        continue_btn.click();
    }

    @Step("Click Finish button")
    public void clickFinishBtn(){
        finish_btn.click();
    }
}

