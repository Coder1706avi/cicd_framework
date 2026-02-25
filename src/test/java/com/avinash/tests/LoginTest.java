package com.avinash.tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.avinash.base.BaseTest;
import com.avinash.pages.LoginPage;
import com.avinash.pages.SecurePage;

public class LoginTest extends BaseTest {

    LoginPage loginPage;
    SecurePage securePage;

    @BeforeMethod
    public void start() {
        setup();
        loginPage = new LoginPage(driver, wait);
        securePage = new SecurePage(driver, wait);
    }

    @Test
    public void validLoginTest() {

        loginPage.login("tomsmith", "SuperSecretPassword!");

        String msg = securePage.getSuccessMessage();
        Assert.assertTrue(msg.contains("You logged into a secure area!"));
    }

    @AfterMethod
    public void end() {
        tearDown();
    }
}