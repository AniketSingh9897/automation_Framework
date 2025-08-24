package com.ui.tests;

import com.constants.Browser;
import com.ui.dataproviders.LoginDataProvider;
import com.ui.pages.HomePage;
import com.ui.pages.LoginPage;
import com.ui.pojo.User;
import org.openqa.selenium.internal.Debug;
import org.testng.annotations.Test;

public class LoginTest2 {

        @Test(description = "verify user is able to login with valid user details",
                groups = {"e2e","sanity"}, dataProviderClass = com.ui.dataproviders.LoginDataProvider.class, dataProvider = "LoginTestDataProvider")
        public void loginTest(User user)  {

            HomePage homePage=new HomePage(Browser.CHROME);
            LoginPage loginPage= homePage.goToLoginPage();
            String userName=loginPage.doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName();
            System.out.println(userName);
        }

    }



