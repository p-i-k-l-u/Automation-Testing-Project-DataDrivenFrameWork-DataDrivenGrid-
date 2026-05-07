package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Calendar;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.*;

public class ExcelReader {

	private String path;
	private XSSFWorkbook workbook;
	private XSSFSheet sheet;
	private XSSFRow row;
	private XSSFCell cell;

	// Constructor
	public ExcelReader(String path) {
		this.path = path;
		try (FileInputStream fis = new FileInputStream(path)) {
			workbook = new XSSFWorkbook(fis);
		} catch (Exception e) {
			System.out.println("Error loading Excel file: " + e.getMessage());
		}
	}

	// ================= ROW COUNT =================
	public int getRowCount(String sheetName) {
		sheet = workbook.getSheet(sheetName);
		if (sheet == null)
			return 0;

		return sheet.getLastRowNum() + 1;
	}

	// ================= GET CELL DATA (BY COLUMN NAME) =================
	public String getCellData(String sheetName, String colName, int rowNum) {

		try {
			if (rowNum <= 0)
				return "";

			sheet = workbook.getSheet(sheetName);
			if (sheet == null)
				return "";

			row = sheet.getRow(0);
			if (row == null)
				return "";

			int colNum = -1;

			for (int i = 0; i < row.getLastCellNum(); i++) {
				if (row.getCell(i).getStringCellValue().trim().equalsIgnoreCase(colName)) {
					colNum = i;
					break;
				}
			}

			if (colNum == -1)
				return "";

			row = sheet.getRow(rowNum - 1);
			if (row == null)
				return "";

			cell = row.getCell(colNum);
			if (cell == null)
				return "";

			return getCellValue(cell);

		} catch (Exception e) {
			return "";
		}
	}

	// ================= GET CELL DATA (BY COLUMN INDEX) =================
	public String getCellData(String sheetName, int colNum, int rowNum) {

		try {
			if (rowNum <= 0)
				return "";

			sheet = workbook.getSheet(sheetName);
			if (sheet == null)
				return "";

			row = sheet.getRow(rowNum - 1);
			if (row == null)
				return "";

			cell = row.getCell(colNum);
			if (cell == null)
				return "";

			return getCellValue(cell);

		} catch (Exception e) {
			return "";
		}
	}

	// ================= CORE CELL VALUE =================
	private String getCellValue(Cell cell) {

		switch (cell.getCellType()) {

		case STRING:
			return cell.getStringCellValue();

		case NUMERIC:
		case FORMULA:

			if (DateUtil.isCellDateFormatted(cell)) {
				Calendar cal = Calendar.getInstance();
				cal.setTime(cell.getDateCellValue());

				return cal.get(Calendar.DAY_OF_MONTH) + "/" + (cal.get(Calendar.MONTH) + 1) + "/"
						+ cal.get(Calendar.YEAR);
			} else {
				return String.valueOf(cell.getNumericCellValue());
			}

		case BOOLEAN:
			return String.valueOf(cell.getBooleanCellValue());

		case BLANK:
			return "";

		default:
			return "";
		}
	}

	// ================= SET CELL DATA =================
	public boolean setCellData(String sheetName, String colName, int rowNum, String data) {

		try {
			sheet = workbook.getSheet(sheetName);
			if (sheet == null)
				return false;

			row = sheet.getRow(0);
			int colNum = -1;

			for (int i = 0; i < row.getLastCellNum(); i++) {
				if (row.getCell(i).getStringCellValue().equalsIgnoreCase(colName)) {
					colNum = i;
					break;
				}
			}

			if (colNum == -1)
				return false;

			row = sheet.getRow(rowNum - 1);
			if (row == null)
				row = sheet.createRow(rowNum - 1);

			cell = row.getCell(colNum);
			if (cell == null)
				cell = row.createCell(colNum);

			cell.setCellValue(data);

			FileOutputStream fileOut = new FileOutputStream(path);
			workbook.write(fileOut);
			fileOut.close();

		} catch (Exception e) {
			return false;
		}

		return true;
	}

	// ================= COLUMN COUNT =================
	public int getColumnCount(String sheetName) {
		sheet = workbook.getSheet(sheetName);
		if (sheet == null)
			return -1;

		row = sheet.getRow(0);
		if (row == null)
			return -1;

		return row.getLastCellNum();
	}

	// ================= SHEET EXIST =================
	public boolean isSheetExist(String sheetName) {
		return workbook.getSheet(sheetName) != null;
	}
}