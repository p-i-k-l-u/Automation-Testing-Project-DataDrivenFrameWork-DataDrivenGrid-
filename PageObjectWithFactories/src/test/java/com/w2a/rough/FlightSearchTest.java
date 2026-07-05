package com.w2a.rough;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.w2a.pages.actions.HomePage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FlightSearchTest {

    @Test
    public void flightSearch() {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.expedia.co.in/");

        HomePage home = PageFactory.initElements(driver, HomePage.class);

    }
}