package com.w2a.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.w2a.base.BasePage;

public class ZohoAppPage extends BasePage {

    // Constructor
    public ZohoAppPage(WebDriver driver) {

        super(driver);
    }

    // CRM App Locator
    By crmApp =
            By.xpath("//span[text()='CRM']");

    // Open CRM
    public CRMHomePage openCRM() {

        click(crmApp);

        return new CRMHomePage(driver);
    }
}