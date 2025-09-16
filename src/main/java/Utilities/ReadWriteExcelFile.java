package Utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadWriteExcelFile {

	private XSSFWorkbook workbook;
	private XSSFSheet sheet;
	private String excelFilePath;
	static CommonMethods cm;

	public void setExcelFile(String sheetName) throws IOException {

		excelFilePath = System.getProperty("user.dir") + "\\src\\test\\resources\\ExcelData\\icicipruamc.xlsx";
		File file = new File(excelFilePath);

		FileInputStream inputStream = new FileInputStream(file);
		workbook = new XSSFWorkbook(inputStream);
		sheet = workbook.getSheet(sheetName);
	}

	public void setExcelFile1(String excelNamePath) throws IOException {
		// System.out.println(excelName + ", " + sheetName);
		// excelFilePath = System.getProperty("user.dir") +
		// "\\src\\test\\resources\\ExcelData\\" + excelName + ".xlsx";
		File file = new File(excelNamePath);

		FileInputStream inputStream = new FileInputStream(file);
		workbook = new XSSFWorkbook(inputStream);

	}

	public void setExcelFile(String sheetName, String excelName) throws IOException {
		// System.out.println("Inside setExcelFile - "+excelName + ", " + sheetName);
		excelFilePath = System.getProperty("user.dir") + "\\src\\test\\resources\\ExcelData\\" + excelName + ".xlsx";
		File file = new File(excelFilePath);

		FileInputStream inputStream = new FileInputStream(file);
		workbook = new XSSFWorkbook(inputStream);
		sheet = workbook.getSheet(sheetName);
		if (sheet == null) {
			workbook.createSheet(sheetName);
			sheet = workbook.getSheet(sheetName);
		}
	}

	public void setExcelFile(String path, String sheetName, String excelName) throws IOException {
//		System.out.println(excelName + ", " + sheetName);
		excelFilePath = path;
		File file = new File(excelFilePath);

		FileInputStream inputStream = new FileInputStream(file);
		workbook = new XSSFWorkbook(inputStream);
		sheet = workbook.getSheet(sheetName);
		if (sheet == null) {
			workbook.createSheet(sheetName);
			sheet = workbook.getSheet(sheetName);
		}
	}

	public String getCellData(int rowNumber, int cellNumber) {
		String value = null;
		sheet.getRow(rowNumber).getCell(cellNumber,
				org.apache.poi.xssf.usermodel.XSSFRow.MissingCellPolicy.CREATE_NULL_AS_BLANK);
		sheet.getRow(rowNumber).getCell(cellNumber, XSSFRow.MissingCellPolicy.CREATE_NULL_AS_BLANK);
		CellType cellType = sheet.getRow(rowNumber).getCell(cellNumber).getCellType();

		if (cellType == CellType.NUMERIC) {
			double doubleVal = sheet.getRow(rowNumber).getCell(cellNumber).getNumericCellValue();
			value = String.valueOf(doubleVal);
		}
		if (cellType == CellType.STRING)
			value = sheet.getRow(rowNumber).getCell(cellNumber).getStringCellValue();
		if (cellType == CellType.ERROR)
			value = String.valueOf(sheet.getRow(rowNumber).getCell(cellNumber).getErrorCellValue());
		if (cellType == CellType.BLANK)
			value = "";
		if (cellType == CellType.FORMULA)
			value = sheet.getRow(rowNumber).getCell(cellNumber).getCellFormula();
		if (cellType == CellType.BOOLEAN)
			value = String.valueOf(sheet.getRow(rowNumber).getCell(cellNumber).getBooleanCellValue());
		return value;
	}

	public int getRowCountInSheet() {
		int rowcount = sheet.getLastRowNum() - sheet.getFirstRowNum();
		return rowcount;
	}

	public int getRowCount(int c) {
		int rowCount = sheet.getLastRowNum() - sheet.getFirstRowNum();
		int count = 0;
		for (int i = 0; i < rowCount; i++) {

			boolean isEmptyStringCell = false;
			boolean isBlankCell2;
			if (sheet.getRow(i) != null) {
				isBlankCell2 = CellType.BLANK == sheet.getRow(i).getCell(c).getCellType();
				isEmptyStringCell = sheet.getRow(i).getCell(c).getStringCellValue().trim().isEmpty()
						|| String.valueOf(sheet.getRow(i).getCell(c)).trim().length() == 0
						|| getCellData(i, c).isEmpty() || sheet.getRow(i).getCell(c) == null;
				if (!isBlankCell2
						|| (!isEmptyStringCell && CellType.STRING == sheet.getRow(i).getCell(c).getCellType())) {
					count++;
				}
			}
		}
		return count + 1;
	}

	public int getColumnCount(int r) {
		int colCount = sheet.getRow(r).getLastCellNum();
		int count = 0;
		for (int i = 0; i < colCount; i++) {
			boolean isEmptyStringCell = false;
			boolean isNullCell = false;
			boolean isBlankCell2;
			isNullCell = sheet.getRow(r).getCell(i) == null;
			if (!isNullCell) {
				isBlankCell2 = CellType.BLANK == sheet.getRow(r).getCell(i).getCellType();
				isEmptyStringCell = sheet.getRow(r).getCell(i).getStringCellValue().trim().isEmpty()
						|| String.valueOf(sheet.getRow(r).getCell(i)).trim().length() == 0;
				if (!isBlankCell2 || !isEmptyStringCell) {
					count++;
				}
			}
		}
		return count;
	}

	public int getColCountInSheet(int rowNumber) {
		int noOfColumns = sheet.getRow(rowNumber).getLastCellNum();
		return noOfColumns;
	}

	public void setCellValue(int rowNum, int cellNum, Object cellValue) throws IOException {
		// System.out.println(rowNum + ", " + cellNum + ", " + cellValue);
		sheet.getRow(rowNum).createCell(cellNum).setCellValue(String.valueOf(cellValue));

		FileOutputStream outputStream = new FileOutputStream(excelFilePath);
		workbook.write(outputStream);
	}


	public void setStatus(String excelSheetName, String result) throws IOException {
		// boolean isBlankCell2 = CellType.BLANK ==
		// sheet.getRow(0).getCell(2).getCellType();
//		System.out.println(rowNum+", "+isBlankCell2+", "+sheet.getRow(0).getCell(2).getCellType()+", "+sheet.getRow(0).getCell(2).getStringCellValue().trim().isEmpty()+", "+sheet.getRow(0).getCell(2).getStringCellValue()+"Yes "+sheet.getRow(9).createCell(1));
//		System.out.println(sheet.getRow(9).createCell(1).getCellType());
		XSSFSheet sheet = workbook.getSheet(excelSheetName);
		// System.out.println(sheet);
		int column = 2;
		int rowNum = getRowCount(1);
		try {
			int i = 0;
			while (i < rowNum + 1) {
				// System.out.println(i + " " + column+" "+sheet);

				if (sheet.getRow(i).getCell(column) == null) {

					if (result == "Pass") {
						try {
//							System.out.println(
//									"In If then in try - " + sheet.getRow(i - 1).getCell(column).getStringCellValue());
						} catch (Exception e1) {
						}

						// System.out.println(i + " " + column + " In If then in if - " + result);
						sheet.getRow(i).createCell(column).setCellValue(result);
						break;

					}
					if (result.contains("Fail")) {
						// System.out.println("In fail if");
						String[] a = new String[2];
						a = result.split(" ");
						// System.out.println(a[0]);
						String a1 = result.substring(5);
						// System.out.println(a1);
						String[] b = new String[2];
						b = a1.split("Build info:");
						// System.out.println(b[0]);
						// System.out.println(b[1]);

						// System.out.println(i + " " + column + " " + a[0]);
						sheet.getRow(i).createCell(column).setCellValue(a[0]);
						sheet.getRow(i).createCell(column + 1).setCellValue(b[0]);
						sheet.getRow(0).getCell(column + 1).setCellValue("Description");
						break;

					}
				} else {
					// System.out.println("In else");
				}
				sheet.getRow(0).getCell(column).setCellValue("Status");
				i++;

			}
		} catch (Exception e) {

		}

		FileOutputStream outputStream = new FileOutputStream(excelFilePath);
		workbook.write(outputStream);
		System.out.println("Status updated in excel");
	}

	public void setStatus(int rowNum, Map<String, String> calculatedValues) throws IOException {
	    // Get or create header row
	    Row headerRow = sheet.getRow(0);
	    if (headerRow == null) {
	        headerRow = sheet.createRow(0);
	    }

	    // Create header cell style (bold + light blue background)
	    CellStyle headerStyle = workbook.createCellStyle();
	    Font font = workbook.createFont();
	    font.setBold(true);
	    headerStyle.setFont(font);
	    headerStyle.setFillForegroundColor(IndexedColors.LIGHT_CORNFLOWER_BLUE.getIndex());
	    headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
	    headerStyle.setAlignment(HorizontalAlignment.CENTER);

	    // Step 1: Preserve existing headers
	    Map<String, Integer> columnIndexes = new LinkedHashMap<>();
	    int nextCol = 0;
	    for (int i = 0; i < headerRow.getLastCellNum(); i++) {
	        Cell cell = headerRow.getCell(i);
	        if (cell != null && !cell.getStringCellValue().trim().isEmpty()) {
	            columnIndexes.put(cell.getStringCellValue().trim(), i);
	            nextCol = Math.max(nextCol, i + 1);
	        }
	    }

	    // Step 2: Add new headers from calculatedValues after existing ones
	    for (String key : calculatedValues.keySet()) {
	        if (!columnIndexes.containsKey(key)) {
	            columnIndexes.put(key, nextCol++);
	        }
	    }

	    // Step 3: Write/Update header cells with formatting
	    for (Map.Entry<String, Integer> entry : columnIndexes.entrySet()) {
	        String header = entry.getKey();
	        int col = entry.getValue();
	        Cell cell = headerRow.getCell(col);
	        if (cell == null) {
	            cell = headerRow.createCell(col);
	            cell.setCellValue(header);
	            cell.setCellStyle(headerStyle);
	        } else if (cell.getStringCellValue().isEmpty()) {
	            cell.setCellValue(header);
	            cell.setCellStyle(headerStyle);
	        }
	    }

	    // Step 4: Write values from calculatedValues into same rowNum
	    Row dataRow = sheet.getRow(rowNum);
	    if (dataRow == null) {
	        dataRow = sheet.createRow(rowNum);
	    }

	    for (Map.Entry<String, String> entry : calculatedValues.entrySet()) {
	        String key = entry.getKey();
	        int colIndex = columnIndexes.get(key); // get correct column for key
	        Cell cell = dataRow.getCell(colIndex);
	        if (cell == null) {
	            cell = dataRow.createCell(colIndex);
	        }
	        cell.setCellValue(entry.getValue() != null ? entry.getValue() : "");
	    }

	    // Auto-size all columns used
	    for (int colIndex : columnIndexes.values()) {
	        sheet.autoSizeColumn(colIndex);
	    }

	    // Save file
	    try (FileOutputStream out = new FileOutputStream(excelFilePath)) {
	        workbook.write(out);
	    }

	    System.out.println("[INFO] Excel data updated for testcase row: " + rowNum);
	}


	// Utility to create styled header cells
	private CellStyle createHeaderStyle(Workbook workbook) {
		CellStyle style = workbook.createCellStyle();

		// Background color
	    style.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
//	    style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		// Bold font
		Font font = workbook.createFont();
		font.setBold(true);
		font.setColor(IndexedColors.WHITE.getIndex());
		style.setFont(font);

		// Center alignment
		style.setAlignment(HorizontalAlignment.CENTER);
		style.setVerticalAlignment(org.apache.poi.ss.usermodel.VerticalAlignment.CENTER);

		return style;
	}

//	 System.out.println("[INFO] Excel updated successfully for row #" + nextRowNum);

	public void writeToReport(Map<Integer, Object[]> map) throws IOException {
		Set<Integer> keyset = map.keySet();
		try {
			int rownum = 1;
			for (Integer key : keyset) {
				// System.out.println("Reached here 1");
				Row row = sheet.createRow(rownum++);
				Object[] objArr = map.get(key);
				int cellnum = 0;
				for (Object obj : objArr) {
					// System.out.println("Reached here 2");
					Cell cell = row.createCell(cellnum++);
					if (obj instanceof Date)
						cell.setCellValue((Date) obj);
					else if (obj instanceof Boolean)
						cell.setCellValue((Boolean) obj);
					else if (obj instanceof String)
						cell.setCellValue((String) obj);
					else if (obj instanceof Double)
						cell.setCellValue((Double) obj);
				}
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		FileOutputStream outputStream = new FileOutputStream(excelFilePath);
		workbook.write(outputStream);
		System.out.println("Steps added in report");

	}

	public String[][] getExcelDataUsingDataProvider() {
		String[][] data = null;
		try {
			// System.out.println(getRowCountInSheet());

			int rowCount = sheet.getLastRowNum() - sheet.getFirstRowNum();
			int count = 0;
			for (int i = 0; i < rowCount; i++) {

				boolean isEmptyStringCell = false;
				boolean isBlankCell2;
				try {
					if (sheet.getRow(i) != null) {
						isBlankCell2 = CellType.BLANK == sheet.getRow(i).getCell(0).getCellType();
						isEmptyStringCell = sheet.getRow(i).getCell(0).getStringCellValue().trim().isEmpty()
								|| String.valueOf(sheet.getRow(i).getCell(0)).trim().length() == 0
								|| getCellData(i, 0).isEmpty() || sheet.getRow(i).getCell(0) == null;
						if (!isBlankCell2 || (!isEmptyStringCell
								&& CellType.STRING == sheet.getRow(i).getCell(0).getCellType())) {
							count++;
						}
					}
				} catch (Exception e) {
				}
			}
			// System.out.println(count);

			rowCount = count + 1;
			int columnCount = sheet.getRow(0).getLastCellNum();
			// System.out.println( sheet.getRow(2).getCell(4).getCellType());
			data = new String[rowCount - 1][columnCount];
			for (int i = 1; i < rowCount; i++) {
				for (int j = 0; j < columnCount; j++) {
					// System.out.println(i+", "+j+", "+getCellData(i, j));
					data[i - 1][j] = getCellData(i, j);
				}
			}

			/*
			 * for (int i = 0; i < data.length; i++) { for (int j = 0; j < data[0].length;
			 * j++) { System.out.print(data[i][j]+", "); } System.out.println(k++);
			 * System.out.println(); }
			 */

		} catch (Exception e) {
			System.out.println("The exception is: " + e.getMessage());
		}
		return data;
	}

	public String[][] getExcelUsernamePassword() {
		String[][] data = null;
		try {
			int row = getRowCount(1);
			// int column = getColumnCount(0);
			System.out.println(row + ", " + 2);
			data = new String[row][2];
			for (int i = 1; i <= row; i++) {
				for (int j = 1; j <= 2; j++) {
					if ((getCellData(i, j) != null || getCellData(i, j) != "" || !getCellData(i, j).isEmpty())
							&& CellType.STRING == sheet.getRow(i).getCell(j).getCellType()
							|| CellType.BLANK != sheet.getRow(i).getCell(j).getCellType())
						data[i - 1][j - 1] = getCellData(i, j);
				}
			}
		} catch (Exception e) {
			System.out.println("The exception is: " + e.getMessage());
		}

//		for (int i = 0; i < data.length; i++) {
//			for (int j = 0; j < data[0].length; j++) {
//				System.out.print(data[i][j] + ", ");
//			}
//			System.out.println();
//		}

		String res[][] = deleteNull(data);
		String[][] s1 = new String[res.length][];
		int k1 = 0;
		for (int i = 0; i < res.length; i++) {
			ArrayList<Object> list = new ArrayList<Object>();
			for (int j = 0; j < res[i].length; j++) {
				if (res[i][j] != null) {
					list.add(res[i][j]);
				}
			}
			s1[k1++] = list.toArray(new String[list.size()]);
		}

//		for (String temp[] : s1) {
//			System.out.println("." + Arrays.toString(temp));
//		}
		return s1;
	}

	static int columnNameNo;

	public String[][] getForgotUsernamePassword(String c) {
		String[][] data = null;

		try {
			int row = getRowCount(1);
			int column = getColumnCount(0);
			// System.out.println(row + ", " + column);
			data = new String[row][column];
			for (int i = 1; i <= row; i++) {
				for (int j = 1; j <= column; j++) {
					// System.out.println(getCellData(i, j) + ", " +
					// sheet.getRow(i).getCell(j).getCellType());
					if (sheet.getRow(0).getCell(j).toString().trim().equalsIgnoreCase(c)) {
						columnNameNo = j - 1;
						// System.out.println(j + ", " +columnNameNo+", " + ", " +
						// sheet.getRow(0).getCell(j).toString());
					}
					if (sheet.getRow(0).getCell(j).toString().trim().equalsIgnoreCase(c)
							|| sheet.getRow(0).getCell(j).toString().trim().equalsIgnoreCase("Email"))
						if ((getCellData(i, j) != null || getCellData(i, j) != "" || !getCellData(i, j).isEmpty())
								&& CellType.STRING == sheet.getRow(i).getCell(j).getCellType()
								|| CellType.BLANK != sheet.getRow(i).getCell(j).getCellType()) {
							data[i - 1][j - 1] = getCellData(i, j).trim();
						}
				}
			}
		} catch (Exception e) {
			System.out.println("The exception iss: " + e.getMessage());
		}
		String res[][] = deleteNull(data);
		String[][] s1 = new String[res.length][];
		int k1 = 0;
		for (int i = 0; i < res.length; i++) {
			ArrayList<Object> list = new ArrayList<Object>();
			for (int j = 0; j < res[i].length; j++) {
				if (res[i][j] != null) {
					list.add(res[i][j]);
				}
			}
			s1[k1++] = list.toArray(new String[list.size()]);
		}

//		for (String temp[] : s1) {
//			System.out.println("." + Arrays.toString(temp));
//		}
		return s1;
	}

	public void setNewPassword(String newPassword, String onColumn) throws IOException {
		try {
			int column = sheet.getRow(0).getLastCellNum();
			for (int j = 1; j <= column; j++) {
				if (getCellData(0, j).trim().equalsIgnoreCase(onColumn)) {
					int row = getRowCount(j);
					// System.out.println(onColumn + ", " + row + ", " + j);
					sheet.getRow(2).createCell(j).setCellValue(newPassword);
					System.out.println(newPassword + ", " + row + ", " + j + ", " + getCellData(0, j));
				}
			}
		} catch (Exception e) {
			System.out.println("The exception is: " + e.getMessage());
		}
		FileOutputStream outputStream = new FileOutputStream(excelFilePath);
		workbook.write(outputStream);
		System.out.println("NewPassword updated in excel");
	}

	public String getDataUsingColumnName(String columnValue) {
		String nextColumnName = null;
		// System.out.println("Bank "+getRowCountInSheet());
//		 System.out.println( columnValue);
		for (int i = 0; i < getRowCountInSheet(); i++) {
			if (sheet.getRow(i) != null)
				if (sheet.getRow(i).getCell(0).toString().trim().equals(columnValue))
					nextColumnName = getCellData(i, 1).trim();
		}
		// System.out.println( nextColumnName);
		return nextColumnName;
	}

	public List<String> getClassesFromExcel() {
		List<String> data = new ArrayList<String>();
		try {
			int row = getRowCount(0);
			for (int i = 0; i < row; i++) {
				// System.out.println("....." + getCellData(i, 1));
				if ((getCellData(i, 1) != null || getCellData(i, 1) != "" || !getCellData(i, 1).isEmpty())
						&& CellType.STRING == sheet.getRow(i).getCell(1).getCellType())
					data.add(getCellData(i, 1));
			}
		} catch (Exception e) {
			System.out.println("The exception is: " + e.getMessage());
		}
		return data;
	}

	public static String[][] deleteNull(String[][] table) {
		boolean flag[] = new boolean[table.length];
		boolean flag2[][] = new boolean[table.length][table[0].length];
		int count = 0;
		for (int i = 0; i < table.length; i++) {

			if (table[i][columnNameNo] == null) {
				// System.out.println(i+", "+columnNameNo+", "+table[i][columnNameNo]);
				flag[i] = true;
				count++;
			} else {
				// System.out.println("Else "+i+", "+columnNameNo+", "+table[i][columnNameNo]);
				for (int j = 0; j < table[i].length; j++)
					if (table[i][j] == null) {
						flag2[i][j] = true;
						break; // if more than 1 null, we are not bothered by that
					}
			}
		}
		String[][] resizedTable = new String[table.length - count][2];
		int k = 0;
		for (int i = 0; i < table.length; i++) {
			if (flag[i]) {
				continue;
			} else {
				int l = 0;
				resizedTable[k] = new String[table[i].length];
				for (int j = 0; j < table[i].length; j++) {
					if (flag2[i][j]) {
						continue;
					} else {
						resizedTable[k][l] = table[i][j];
						l++;
					}
				}
			}
			k++;
		}
		return resizedTable;
	}

	public void deleteAllRowExceptFirst() throws IOException {
		// System.out.println(sheet.getLastRowNum()+"Deleting.... ");
		for (int i = 1; i <= sheet.getLastRowNum(); i++) {
			try {
				Row row = sheet.getRow(i);
				sheet.removeRow(row);
			} catch (Exception e) {
			}
			// System.out.println(i+"Deleting........... ");
		}
		FileOutputStream outputStream = new FileOutputStream(excelFilePath);
		workbook.write(outputStream);
	}

	public void writeDataToExcel(int j, String filePath, String[] data) {
		// XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.getSheet("Invoice Data1");

		// Create a row and put some cells in it.
		System.out.println("Start2");

		System.out.println("Create row");
		Row row = sheet.createRow(j);
		System.out.println("Created row " + j);

		for (int i = 0; i < data.length; i++) {
			row.createCell(i).setCellValue(data[i]);
		}

		// Write the output to a file
		try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
			workbook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
