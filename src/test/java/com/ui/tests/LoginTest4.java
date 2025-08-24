package com.ui.tests;

import com.ui.pages.HomePage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.constants.Browser.CHROME;
import static org.testng.Assert.assertEquals;

public class LoginTest4 {
    HomePage homePage;
    @BeforeMethod(description = "Load Home Page of the Website")
    public void doSetup()
    {
        homePage=new HomePage(CHROME);
    }


    @Test(description = "verify user is able to login with valid user details", groups = {"e2e","sanity"})
    public void loginTest() throws InterruptedException {


        assertEquals(homePage.goToLoginPage().doLoginWith("yuviyuvi338@gmail.com","Dejavu@1996").getUserName(),"Aniket Singh");

}


}
