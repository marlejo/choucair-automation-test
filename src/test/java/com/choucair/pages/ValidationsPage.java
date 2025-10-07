package com.choucair.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ValidationsPage extends PageObject {

    @FindBy(xpath = "//div[@class='product_label']")
    protected WebElementFacade product_lbl;

    @FindBy(xpath = "//h3[@data-test='error' and text()='Username and password do not match any user in this service']")
    protected WebElementFacade error_message;

    @FindBy(xpath = "//div[@class='inventory_item_name']")
    protected List<WebElementFacade> productsList;

    @FindBy(xpath = "//*[@id='checkout_complete_container']/h2")
    protected WebElementFacade thankYouForYourOrder_lbl;
}
