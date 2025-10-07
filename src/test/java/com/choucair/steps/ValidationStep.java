package com.choucair.steps;

import com.choucair.pages.ValidationsPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.WebElementFacade;
import org.junit.Assert;

public class ValidationStep extends ValidationsPage {

    @Step("Verify product label on product page")
    public Boolean productLabelVisible(){
        return product_lbl.isDisplayed();
    }

    @Step("Verify login error message is displayed")
    public Boolean loginErrorMessageVisible(){
        return error_message.isDisplayed();
    }

    @Step("Verify products on shopping cart page")
    public Boolean productsAreDisplayed(){
        for (WebElementFacade product:productsList){
            if (product.isDisplayed()){
                return true;
            }
        }
        return false;
    }

    @Step("Verify shopping cart is empty")
    public Boolean verifyShoppingCartEmpty(){
        for (WebElementFacade product:productsList){
            if (!product.isDisplayed()){
                return false;
            }
        }
        return true;
    }

    @Step("Verify thank you for your order is displayed")
    public Boolean verifyThankYouForYourOrderLbl(){
        return thankYouForYourOrder_lbl.isDisplayed();
    }
}
