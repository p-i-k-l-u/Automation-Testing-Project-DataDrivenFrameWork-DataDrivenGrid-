package com.w2a.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.w2a.base.BasePage;

public class CRMHomePage extends BasePage {

    // Constructor
    public CRMHomePage(WebDriver driver) {

        super(driver);
    }

    // ================= LOCATORS =================

    By leadsMenu = By.xpath("//span[text()='Leads']");

    By accountsMenu = By.xpath("//span[text()='Accounts']");

    By contactsMenu = By.xpath("//span[text()='Contacts']");

    By dealsMenu = By.xpath("//span[text()='Deals']");

    By tasksMenu = By.xpath("//span[text()='Tasks']");

    // ================= ACTION METHODS =================

    public LeadsPage goToLeads() {

        click(leadsMenu);

        return new LeadsPage(driver);
    }

    public AccountsPage goToAccounts() {

        click(accountsMenu);

        return new AccountsPage(driver);
    }

    public ContactsPage goToContacts() {

        click(contactsMenu);

        return new ContactsPage(driver);
    }

    public DealsPage goToDeals() {

        click(dealsMenu);

        return new DealsPage(driver);
    }

    public TasksPage goToTasks() {

        click(tasksMenu);

        return new TasksPage(driver);
    }
}