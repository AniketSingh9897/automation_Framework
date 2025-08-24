package com.ui.pages;

import com.constants.Env;
import com.utility.BrowserUtility;
import com.utility.PropertiesUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


import com.constants.Browser;


public class HomePage extends BrowserUtility {
    private static final By SIGN_IN_LINK_LOCATOR= By.xpath("//a[contains(text(),'Sign')]");


    public HomePage(Browser browserName)
    {
        super(browserName);// to call parent constructor from child class
        goToWebsite(PropertiesUtil.readProperty(Env.QA,"URL"));
        maximizeWindow();
    }


    public LoginPage goToLoginPage() { // Page Functions------> cannot use void!!!
        clickOn(SIGN_IN_LINK_LOCATOR);
        return new LoginPage(getDriver());
    }



}
