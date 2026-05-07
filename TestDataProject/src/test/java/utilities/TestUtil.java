package utilities;

import java.util.Hashtable;

import org.testng.annotations.DataProvider;

public class TestUtil {

	public static boolean isSuiteRunnable(String suiteName) {
		

		ExcelReader excel = new ExcelReader(Constants.SUITE_XL_PATH);
		int row = excel.getRowCount(Constants.SUITE_SHEET);

		for (int rowNum = 2; rowNum <= row; rowNum++) {

			String data = excel.getCellData(Constants.SUITE_SHEET, Constants.SUITENAME_COL, rowNum);

			if (data.equals(suiteName)) {
				String runmode = excel.getCellData(Constants.SUITE_SHEET, Constants.RUNMODE_COL, rowNum);
				if (runmode.equals(Constants.RUNMODE_Y)) {
					return true;
				} else {
					return false;
				}
			}
		}
		return false;

	}

	public static boolean isTestRunnable(String testCaseName, ExcelReader excel) {

		int row = excel.getRowCount(Constants.TESTCASE_SHEET);

		for (int rowNum = 2; rowNum <= row; rowNum++) {

			String data = excel.getCellData(Constants.TESTCASE_SHEET, Constants.TESTCASE_COL, // ✅ FIXED
					rowNum);

			if (data != null && data.trim().equalsIgnoreCase(testCaseName.trim())) {

				String runmode = excel.getCellData(Constants.TESTCASE_SHEET, Constants.RUNMODE_COL, rowNum);

				return runmode.equalsIgnoreCase(Constants.RUNMODE_Y);
			}
		}
		return false;
	}

	@DataProvider
	public static Object[][] getData(String testCase,ExcelReader excel) {
//		ExcelReader excel = new ExcelReader(
//				System.getProperty("user.dir") + "\\src\\test\\resources\\testdata\\AddCustomerSuite.xlsx");

		int rows = excel.getRowCount(Constants.DATA_SHEET);

		System.out.println("Total Rows are : " + rows);

		String testName = testCase;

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
		int i = 0;
		for (int rNum = dataStartRowNum; rNum < (dataStartRowNum + testRows); rNum++) {

			Hashtable<String, String> table = new Hashtable<>();

			for (int cNum = 0; cNum < testCol; cNum++) {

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
