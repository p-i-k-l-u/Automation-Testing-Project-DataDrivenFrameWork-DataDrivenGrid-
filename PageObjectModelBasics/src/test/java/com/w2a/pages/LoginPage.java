package com.w2a.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;

import com.w2a.base.BasePage;

public class LoginPage extends BasePage {

    // Constructor
    public LoginPage(WebDriver driver) {

        super(driver);
    }

    // ================= CSS SELECTORS =================

    // Email Field
    By emailField =
            By.cssSelector("input[type='email']");

    // Next Button
    By nextBtn =
            By.cssSelector("#nextbtn");

    // Password Field
    By passwordField =
            By.cssSelector("input[type='password']");

    // Sign In Button
    By signInBtn =
            By.cssSelector("#nextbtn");

    // ================= LOGIN METHOD =================

    public ZohoAppPage doLogin(
            String username,
            String password) {

        // Wait Email Field
        WebElement email =
                wait.until(
                        ExpectedConditions
                        .presenceOfElementLocated(
                                emailField));

        // JavaScript Executor
        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        // Scroll to Email Field
        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                email);

        // Click Email Field
        js.executeScript(
                "arguments[0].click();",
                email);

        // Wait
        try {

            Thread.sleep(3000);

        } catch (Exception e) {

            e.printStackTrace();
        }

        // Set Email Using JavaScript
        js.executeScript(
                "arguments[0].value=arguments[1];",
                email,
                username);

        // Print Email
        System.out.println(
                "Entered Email : "
                + email.getAttribute("value"));

        // Wait
        try {

            Thread.sleep(2000);

        } catch (Exception e) {

            e.printStackTrace();
        }

        // Click Next
        wait.until(
                ExpectedConditions
                .elementToBeClickable(
                        nextBtn))
                .click();

        // Password Field
        WebElement pass =
                wait.until(
                        ExpectedConditions
                        .visibilityOfElementLocated(
                                passwordField));

        pass.click();

        pass.clear();

        pass.sendKeys(password);

        // Click Sign In
        wait.until(
                ExpectedConditions
                .elementToBeClickable(
                        signInBtn))
                .click();

        // Return Next Page
        return new ZohoAppPage(driver);
    }
}