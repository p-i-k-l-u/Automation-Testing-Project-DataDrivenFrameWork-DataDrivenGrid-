package rough;

import utilities.ExcelReader;
import utilities.TestUtil;

public class CheckingRunmodes {

	public static void main(String[] args) {

		String suiteName = "AddCustomer";

		boolean suiteRunMode = TestUtil.isSuiteRunnable(suiteName);

		System.out.println(suiteRunMode);

		String testCaseName = "AddCustomerTest";

		boolean testRunmode = TestUtil.isTestRunnable(testCaseName,
				new ExcelReader(System.getProperty("user.dir") + "\\src\\test\\resources\\testdata\\AddCustomerSuite.xlsx"));
		System.out.println(testRunmode);
	}

}
