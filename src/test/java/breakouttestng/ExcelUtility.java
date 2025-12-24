package breakouttestng;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	static XSSFWorkbook workbook;

	public static Object[][] getdata(String sheetname) {
		try {
			// System.out.println("ONE");
			workbook= new XSSFWorkbook(new
					FileInputStream(System.getProperty("user.dir")+"/testdata/TestData4.xlsx"));
		} catch (IOException e) {
			System.out.println("Excell file path is not valid :" + e.getMessage());
		}
		XSSFSheet sheet = workbook.getSheet(sheetname);

		int row = sheet.getPhysicalNumberOfRows();
		int column = sheet.getRow(0).getPhysicalNumberOfCells();

		Object[][] arr = new Object[row][column];

		for (int i = 0; i < row; i++) {

			for (int j = 0; j < column; j++) {
				// getting the data from excel and
				// mapping with object array data provider
				// getting the string and map with object
				// arr[i][j] =sheet.getRow(i).getCell(j).getStringCellValue();
				arr[i][j] = getcellvalue(sheetname, i, j);
			}
		}
		return arr;
	}
	
	public static Object[][] getdata(String filename,String sheetname){
		try {
			workbook = new XSSFWorkbook(
					new FileInputStream(System.getProperty("user.dir") + "/testdata/"+filename+".xlsx"));
		} catch (IOException e) {
			System.out.println("Excell file path is not valid :" + e.getMessage());
		}
		XSSFSheet sheet = workbook.getSheet(sheetname);
		int row = sheet.getPhysicalNumberOfRows();
		int column = sheet.getRow(0).getPhysicalNumberOfCells();
		Object[][] arr = new Object[row][column];
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < column; j++) {
				arr[i][j] = getcellvalue(sheetname, i, j);
			}
		}
		return arr;
	}

	public static String getcellvalue(String sheetname, int row, int column) {

		XSSFCell xcell = workbook.getSheet(sheetname).getRow(row).getCell(column);

		// System.out.println("TWO");
		CellType ct = xcell.getCellType();
		// System.out.println("Printing cell type : "+ct);
		String data = "";

		// System.out.println("Three");
		if (ct == CellType.STRING) {
			data = xcell.getStringCellValue();
		} else if (ct == CellType.NUMERIC) {
			double value = xcell.getNumericCellValue();
			data = String.valueOf(value);
		} else if (ct == CellType.BOOLEAN) {
			boolean value = xcell.getBooleanCellValue();
			data = String.valueOf(value);
		} else if (ct == CellType.BLANK) {
			data = "";

			// System.out.println("Null value present ");
		}

		return data;
	}
	
	
}
