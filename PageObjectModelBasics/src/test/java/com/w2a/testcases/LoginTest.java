package com.w2a.testcases;

import org.testng.annotations.Test;

import com.w2a.base.BaseTest;

import com.w2a.pages.LoginPage;
import com.w2a.pages.ZohoAppPage;
import com.w2a.pages.CRMHomePage;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {

        // Login Page
        LoginPage login =
                new LoginPage(driver);

        // Login
        ZohoAppPage app =
                login.doLogin(
                        "your_email@gmail.com",
                        "your_password");

        // Open CRM
        CRMHomePage crm =
                app.openCRM();

        System.out.println(
                "CRM Opened Successfully");
    }
}