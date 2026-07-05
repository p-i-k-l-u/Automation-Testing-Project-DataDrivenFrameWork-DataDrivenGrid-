package com.w2a.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        // Firefox Driver Setup
        WebDriverManager
                .firefoxdriver()
                .setup();

        // Firefox Options
        FirefoxOptions options =
                new FirefoxOptions();

        options.addArguments("--width=1920");

        options.addArguments("--height=1080");

        // Launch Firefox Browser
        driver =
                new FirefoxDriver(options);

        // Maximize Browser
        driver.manage()
                .window()
                .maximize();

        // Wait
        driver.manage()
                .timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(10));

        // Open Zoho Login Page
        driver.get(
                "https://accounts.zoho.in/signin");
    }

    @AfterMethod
    public void tearDown() {

        if(driver != null) {

            driver.quit();
        }
    }
}