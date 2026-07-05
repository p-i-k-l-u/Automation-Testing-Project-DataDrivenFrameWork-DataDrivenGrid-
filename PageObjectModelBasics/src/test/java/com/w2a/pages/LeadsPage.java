package com.w2a.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.w2a.base.BasePage;

public class LeadsPage extends BasePage {

    // Constructor
    public LeadsPage(WebDriver driver) {

        super(driver);
    }

    // ================= LOCATORS =================

    By createLeadBtn =
            By.xpath("//button[text()='Create Lead']");

    By leadNameField =
            By.xpath("//input[@placeholder='Last Name']");

    By saveBtn =
            By.xpath("//button[text()='Save']");

    // ================= ACTION METHODS =================

    public void createLead(String leadName) {

        click(createLeadBtn);

        type(leadNameField, leadName);

        click(saveBtn);
    }
}