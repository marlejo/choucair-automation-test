package com.choucair.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class ShoppingCartPage extends PageObject {

    @FindBy(xpath = "//a[@class='btn_action checkout_button']")
    protected WebElementFacade checkout_btn;

    @FindBy(id = "first-name")
    protected WebElementFacade firstname_input;

    @FindBy(id = "last-name")
    protected WebElementFacade lastname_input;

    @FindBy(id = "postal-code")
    protected WebElementFacade postalcode_input;

    @FindBy(xpath = "//input[@value='CONTINUE']")
    protected WebElementFacade continue_btn;

    @FindBy(xpath = "//a[text()='FINISH']")
    protected WebElementFacade finish_btn;
}
