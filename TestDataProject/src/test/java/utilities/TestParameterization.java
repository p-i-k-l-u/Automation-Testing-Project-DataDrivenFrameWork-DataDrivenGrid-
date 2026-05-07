package utilities;

import java.util.Hashtable;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestParameterization {
	
	@Test(dataProvider="getData")
	
	public void testData(Hashtable<String,String> data) {
		
		
//		System.out.println(data.get("Runmode")+"---"+data.get("customer")+"---"+data.get("currency"));
		System.out.println(data.get("Runmode")+"-----"+data.get("firstname"));
	}
	
	
	
	
	
	
	// Without using HashTables 
//	public void testData(String runmode, String firstname, String lastname, String postcode) {
//		
//		System.out.println(runmode + "----"+firstname+"----"+lastname+"----"+postcode);
//		
//		
//	}
//	
	
	
	
	
	
	@DataProvider
	public Object[][] getData(){
		ExcelReader excel = new ExcelReader(
				System.getProperty("user.dir") + "\\src\\test\\resources\\testdata\\AddCustomerSuite.xlsx");

		int rows = excel.getRowCount(Constants.DATA_SHEET);

		System.out.println("Total Rows are : " + rows);

		String testName = "AddCustomerTest";

		int testCaseRowNum = 0;

		for (int i = 1; i <= rows; i++) {

			String testCaseName = excel.getCellData(Constants.DATA_SHEET, 0, i);

			if (testCaseName.equalsIgnoreCase(testName)) {
				testCaseRowNum = i;
				break;
			}
		}

		System.out.println("TestCase Starts from row num: " + testCaseRowNum);

		int dataStartRowNum = testCaseRowNum + 2;

		// Checking Total Rows in Test Case
		int testRows = 0;
		while (true) {

			String data = excel.getCellData(Constants.DATA_SHEET, 0, dataStartRowNum + testRows);

			if (data == null || data.trim().isEmpty()) {
				break;
			}

			testRows++;
		}

		System.out.println("Total rows of Data Are : " + testRows);

		// Checking Total Col in the Test Case

		int colStartColNum = testCaseRowNum + 1;
		int testCol = 0;
		while (true) {
			String data = excel.getCellData(Constants.DATA_SHEET, testCol, colStartColNum);
			if (data == null || data.trim().isEmpty()) {
				break;
			}
			
			testCol++;
		}
		
		System.out.println("Total Col Are :" + testCol);
		
		
		Object[][] data = new Object[testRows][1];
		
		
		// Printing Data 
		int i=0;
		for(int rNum=dataStartRowNum; rNum<(dataStartRowNum + testRows); rNum++) {
			
			
			Hashtable<String,String> table = new Hashtable<>();
			
			
			
			for(int cNum=0;cNum<testCol;cNum++) {
				
//				System.out.println(excel.getCellData(Constants.DATA_SHEET, cNum, rNum));
				String testData = excel.getCellData(Constants.DATA_SHEET, cNum, rNum);
				String colName = excel.getCellData(Constants.DATA_SHEET, cNum, colStartColNum);
				
				
				table.put(colName, testData);
			}
			data[i][0] = table;
			i++;
		}
		return data;
		
		
		
	}
	
	

}
