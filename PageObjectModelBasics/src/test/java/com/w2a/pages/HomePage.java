package com.w2a.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.w2a.base.BasePage;

public class HomePage extends BasePage {

    // Constructor
    public HomePage(WebDriver driver) {

        super(driver);
    }

    // ================= LOCATORS =================

    By loginBtn = By.cssSelector("a.zgh-login");

    // ================= ACTION METHODS =================

    public LoginPage goToLogin() {

        WebElement login = getElement(loginBtn);

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                login);

        return new LoginPage(driver);
    }
}