package com.w2a.suite.customer.testcases;

import java.util.Hashtable;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utilities.DataProviders;
import utilities.ExcelReader;
import utilities.TestUtil;

public class AddCustomerTest {
	
	@Test(dataProviderClass=DataProviders.class,dataProvider="AddCustomerDP")
	public void addCustomerTest(Hashtable<String , String> data) {
	
	}
	
	
	

}
