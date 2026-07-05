package com.w2a.base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

    protected WebDriver driver;

    protected WebDriverWait wait;

    // Constructor
    public BasePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(40));
    }

    // Click Method
    public void click(By locator) {

        wait.until(
                ExpectedConditions
                .elementToBeClickable(locator))
                .click();
    }

    // Type Method
    public void type(By locator,
                     String value) {

        WebElement element =
                wait.until(
                        ExpectedConditions
                        .visibilityOfElementLocated(
                                locator));

        element.click();

        element.clear();

        element.sendKeys(value);
    }

    // Get Element
    public WebElement getElement(By locator) {

        return wait.until(
                ExpectedConditions
                .visibilityOfElementLocated(
                        locator));
    }
}