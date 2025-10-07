package com.choucair.steps;

import com.choucair.pages.SelectProductPage;
import net.serenitybdd.annotations.Step;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class SelectProductStep extends SelectProductPage {

    @Step("Add products to shopping cart")
    public void addProducts(int quantity){
        for (int i = 0; i < quantity; i++){
            Actions act = new Actions(getDriver());
            act.click(products.get(i)).perform();
        }
    }

    @Step("Click on shopping cart icon")
    public void clickShoppingCartIcon(){
        shoppingCartIcon.click();
    }


}
