package com.w2a.suite.bankmanager.testcases;

import java.util.Hashtable;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utilities.Constants;
import utilities.DataProviders;
import utilities.ExcelReader;
import utilities.TestUtil;

public class OpenAccountTest {
	
	@Test(dataProviderClass=DataProviders.class,dataProvider="AddCustomerDP")
	
	public void openAccountTest(Hashtable<String , String> data) {
	

	}
	
	
	

}
