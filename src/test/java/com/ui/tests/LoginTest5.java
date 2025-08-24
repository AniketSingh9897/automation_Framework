package com.ui.tests;

import com.ui.pages.HomePage;
import com.ui.pojo.User;
import org.openqa.selenium.internal.Debug;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static com.constants.Browser.CHROME;
import static org.testng.Assert.assertEquals;
@Listeners(com.ui.listeners.TestListener.class)
public class LoginTest5 {
    HomePage homePage;
    @BeforeMethod(description = "Load Home Page of the Website")
    public void doSetup()
    {
        homePage=new HomePage(CHROME);
    }


    @Test(description = "verify user is able to login with valid user details",
            groups = {"e2e","sanity"}, dataProviderClass = com.ui.dataproviders.LoginDataProvider.class, dataProvider = "LoginTestDataProvider"
    ,retryAnalyzer = com.ui.listeners.MyRetryAnalyzer.class)

    public void loginTest(User user)  {


        assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(),"Aniket Singh");

}


@Test(description = "verify user is able to login with valid user details",  groups = {"e2e","sanity"}
        , dataProviderClass = com.ui.dataproviders.LoginDataProvider.class, dataProvider = "LoginTestDataCSVProvider",
        retryAnalyzer = com.ui.listeners.MyRetryAnalyzer.class)

public void loginCSVTest(User user)  {


    assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(),"Aniket Singh");

}


    @Test(description = "verify user is able to login with valid user details",  groups = {"e2e","sanity"}
            , dataProviderClass = com.ui.dataproviders.LoginDataProvider.class, dataProvider = "LoginTestExcelDataProvider"
    ,retryAnalyzer = com.ui.listeners.MyRetryAnalyzer.class)

    public void loginExcelTest(User user)  {


        assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(),"Aniket Singh");

    }

}
