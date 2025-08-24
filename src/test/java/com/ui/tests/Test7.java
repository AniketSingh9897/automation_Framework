package com.ui.tests;

import com.ui.pages.HomePage;
import com.ui.pojo.User;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.constants.Browser.CHROME;
import static org.testng.Assert.assertEquals;

public class Test7 {

    HomePage homePage;
    @BeforeMethod(description = "Load Home Page of the Website")
    public void doSetup()
    {
        homePage=new HomePage(CHROME);
    }
    @Test(description = "Verifies with the valid user is able to login into the application", groups = { "e2e",
            "sanity" }, dataProviderClass = com.ui.dataproviders.LoginDataProvider.class,
            dataProvider = "LoginTestExcelDataProvider", retryAnalyzer = com.ui.listeners.MyRetryAnalyzer.class)
    public void loginExcelTest(User user) {

        assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(),
                "Jatin Sharma");

    }
}
