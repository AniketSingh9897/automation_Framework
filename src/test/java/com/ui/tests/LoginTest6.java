package com.ui.tests;

import com.ui.pages.HomePage;
import com.ui.pojo.User;
import com.utility.BrowserUtility;
import org.junit.After;
import org.testng.annotations.*;
import org.testng.annotations.Test;
import static com.constants.Browser.CHROME;

import static org.testng.Assert.assertEquals;
@Listeners(com.ui.listeners.TestListener.class)

public class LoginTest6 extends TestBase{




    @Test(description = "verify user is able to login with valid user details",  groups = {"e2e","sanity"}
            , dataProviderClass = com.ui.dataproviders.LoginDataProvider.class, dataProvider = "LoginTestExcelDataProvider"
            ,retryAnalyzer = com.ui.listeners.MyRetryAnalyzer.class)

    public void loginExcelTest(User user){

        assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(),user.getPassword()).getUserName(),"Jatin Sharma");

    }






}
