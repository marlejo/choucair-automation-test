package com.choucair.utilities;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.core.pages.PageObject;

public class WebSite {
    @Steps(shared = true)
    PageObject po;

    @Step("Open browser and navigate to")
    public void navigate(String url){
        po.setDefaultBaseUrl(url);
        po.open();
    }
}
