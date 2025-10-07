package com.choucair.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends PageObject {

    @FindBy(id = "user-name")
    protected WebElementFacade username_input;

    @FindBy(id = "password")
    protected WebElementFacade password_input;

    @FindBy(id = "login-button")
    protected WebElementFacade login_btn;



}
