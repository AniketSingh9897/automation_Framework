package com.ui.tests;

import com.ui.pages.HomePage;
import com.utility.BrowserUtility;
import com.utility.LoggerUtlity;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeMethod;

import static com.constants.Browser.CHROME;


public class TestBase {
    protected HomePage homePage;
    Logger logger = LoggerUtlity.getLogger(this.getClass());

    @BeforeMethod(description = "Load Home Page of the Website")
    public void doSetup()
    {
        homePage=new HomePage(CHROME);
    }

    public BrowserUtility getInstance() {
        return homePage;

    }
}