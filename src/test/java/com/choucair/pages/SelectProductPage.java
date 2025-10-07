package com.choucair.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

import java.util.List;

@DefaultUrl("https://www.saucedemo.com/v1/inventory.html")
public class SelectProductPage extends PageObject {

    @FindBy(xpath = "//button[@class='btn_primary btn_inventory']")
    protected List<WebElementFacade> products;

    @FindBy(xpath = "//*[@id='shopping_cart_container']/a")
    protected WebElementFacade shoppingCartIcon;
}
