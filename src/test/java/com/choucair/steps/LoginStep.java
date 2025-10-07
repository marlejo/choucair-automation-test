package com.choucair.steps;

import com.choucair.pages.LoginPage;
import net.serenitybdd.annotations.Step;

public class LoginStep extends LoginPage {

    @Step("Type username")
    public void typeUsername(String username){
        username_input.sendKeys(username);
    }

    @Step("Type password")
    public void typePassword(String password){
        password_input.sendKeys(password);
    }

    @Step("Click Login Button")
    public void clickLogin(){
        login_btn.click();
    }
}
