package com.ui.tests;

import com.utility.BrowserUtility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    public static void main(String[] args) {




    WebDriver wd=new ChromeDriver();
    BrowserUtility browserUtility=new BrowserUtility(wd);

        browserUtility.goToWebsite("http://www.automationpractice.pl/index.php");


        browserUtility.maximizeWindow();


        By signInLocator= By.xpath("//a[contains(text(),'Sign')]");
        browserUtility.clickOn(signInLocator);


        By emailTextBoxLocator= By.id("email");
        browserUtility.enterText(emailTextBoxLocator,"yuviyuvi338@gmail.com");




        By passwordTextBoxLocator= By.id("passwd");
        browserUtility.enterText(passwordTextBoxLocator,"Dejavu@1996");


        By submitLoginButtonLocator=By.id("SubmitLogin");
        browserUtility.clickOn(submitLoginButtonLocator);


    }




}


