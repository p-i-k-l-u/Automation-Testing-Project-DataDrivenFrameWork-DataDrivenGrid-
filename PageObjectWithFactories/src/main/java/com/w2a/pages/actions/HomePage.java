package com.w2a.pages.actions;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage {
	
	@FindBy(css = "tab-flight-tab")
	
	public WebElement flightTab;
	
	public void gotoFlights() {
		
		flightTab.click();
		
	}
	
	public void gotoHotels() {
		
		
	}
	
	public void FlightAndHotels() {
		
	}
	
	public void bookAFlight(String from , String to , String departing , String returning , String noOfAdults, String noOfChildren) {
		
	}

}
