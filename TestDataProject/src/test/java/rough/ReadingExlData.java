package rough;

import utilities.Constants;
import utilities.ExcelReader;

public class ReadingExlData {

	public static void main(String[] args) {

		ExcelReader excel = new ExcelReader(
				System.getProperty("user.dir") + "\\src\\test\\resources\\testdata\\AddCustomerSuite.xlsx");

		int rows = excel.getRowCount(Constants.DATA_SHEET);

		System.out.println("Total Rows are : " + rows);

		String testName = "OpenAccountTest";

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
		
		
		// Printing Data 
		
		for(int rNum=dataStartRowNum; rNum<(dataStartRowNum + testRows); rNum++) {
			
			for(int cNum=0;cNum<testCol;cNum++) {
				
				System.out.println(excel.getCellData(Constants.DATA_SHEET, cNum, rNum));
				
				
			}
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}
}