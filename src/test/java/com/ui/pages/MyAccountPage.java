package com.ui.pages;

import com.utility.BrowserUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyAccountPage extends BrowserUtility {



    private static final By USERNAME_LOCATOR= By.xpath("//a[@title='View my customer account']");


    public MyAccountPage(WebDriver driver)
    {


        super(driver);// to call parent constructor from child class
    }


    public String getUserName()
    {

        return getVisibleText(USERNAME_LOCATOR);
    }



}
