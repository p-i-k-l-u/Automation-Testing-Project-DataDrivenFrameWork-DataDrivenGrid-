package com.w2a.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.w2a.base.BasePage;

public class AccountsPage extends BasePage {
	
	
	public AccountsPage(WebDriver driver) {
		super(driver);
	}
	
	

	By createAccountBtn = By.xpath("//button[text()='Create Account']");
	
	
	
	public void createAccount() {
		click(createAccountBtn);
	}

}
