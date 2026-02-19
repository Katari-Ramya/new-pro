package HandlingExcelFile;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadExcelFile {
	public static final String excelpath = "./src/test/resources/SeleniumBatchM14.xlsx";

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		String data = readSingleData("BasicDetails", 0, 1);
		System.out.println(data);

		writeNewData("BasicDetails_3", 1, 0, "Ramya");
		updateNewData("BasicDetails", 1, 1, "Sannvi");

	}

	public static String readSingleData(String sheet, int row, int cell)
			throws EncryptedDocumentException, IOException {

		// 1.Covert External resources File Into Java Understandable
		FileInputStream fis = new FileInputStream(excelpath);

		// 2.Create an work Book Using Work Book Factory
		Workbook book = WorkbookFactory.create(fis);

		// 3.Read the Data
		String data = book.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		System.out.println("Read data is Completed");

		return data;

	}

	public static void writeNewData(String sheet, int row, int cell, String data)
			throws EncryptedDocumentException, IOException {
		// 1.Covert External resources File Into Java Understandable
		FileInputStream fis = new FileInputStream(excelpath);

		// 2.Create an work Book Using Work Book Factory
		Workbook book = WorkbookFactory.create(fis);

		// 3. Write the New Data in new sheet, row, column

		book.createSheet(sheet).createRow(row).createCell(cell).setCellValue(data);

		// 4. Convert java understandable into External file

		FileOutputStream fos = new FileOutputStream(excelpath);
		// 5. Call the write method and pass fos reff

		book.write(fos);

		// 6. Close the workbook
		book.close();

		System.out.println("New Data Written Successfully");

	}

	public static void updateNewData(String sheet, int row, int column, String data)
			throws EncryptedDocumentException, IOException {
		// 1. Convert External File into Java Understandable
		FileInputStream fis = new FileInputStream(excelpath);

		// 2. Create an workbook using WorkBookFactory
		Workbook book = WorkbookFactory.create(fis);

		// 3. Write the New Data in new sheet, row, column
		book.getSheet(sheet).getRow(row).createCell(column).setCellValue(data);

		// 4. Convert java understandable into External file
		FileOutputStream fos = new FileOutputStream(excelpath);

		// 5. Call the write method and pass fos reff
		book.write(fos);

		// 6. Close the workbook
		book.close();

		System.out.println("New data updated successfully");

	}

}
