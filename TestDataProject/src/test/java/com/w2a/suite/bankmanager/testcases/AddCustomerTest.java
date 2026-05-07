package com.w2a.suite.bankmanager.testcases;

import java.util.Hashtable;

import org.testng.annotations.Test;

import utilities.Constants;
import utilities.DataProviders;
import utilities.ExcelReader;
import utilities.TestUtil;

public class AddCustomerTest {
	
	@Test(dataProviderClass=DataProviders.class,dataProvider="AddCustomerDP")
	public void addCustomerTest(Hashtable<String , String> data) {
	
		
		
		ExcelReader excel = new ExcelReader(Constants.SUITE1_XL_PATH);
		System.out.println( "Suite : " + TestUtil.isSuiteRunnable("AddCustomerSuite"));

	}
	
	
	/*
	 * Suite
	 * TestCase
	 * Data	 
	 * 
	 */
	
	
	
	
	

}
