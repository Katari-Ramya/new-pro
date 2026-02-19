package HandlingExcelFile;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class excel {

	public static final String excelpath = "./src/test/resources/SeleniumBatchM14.xlsx";

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		String data = readsingledata("BasicDetails", 0, 1, "Test_01");
		System.out.println(data);

		writeNewdata("BatchDetails_4", 1, 0, "Anusha");

		updateNewdata("BasicDetails", 1, 1, "Sannvi");

	}

	public static String readsingledata(String sheet, int row, int column, String data)
			throws EncryptedDocumentException, IOException {

		// 1. Convert External File into Java Undersandable file
		FileInputStream fis = new FileInputStream(excelpath);

		// 2. Create an workbook using WorkBookFactory
		Workbook book = WorkbookFactory.create(fis);

		// 3. Read the Data
		book.getSheet(sheet).getRow(row).getCell(column).getStringCellValue();
		System.out.println("Read data is completed");

		return data;

	}

	public static void writeNewdata(String sheet, int row, int column, String data)
			throws EncryptedDocumentException, IOException {

		// 1. Convert External File into Java Undersandable
		FileInputStream fis = new FileInputStream(excelpath);

		// 2. Create an workbook using WorkBookFactory
		Workbook book = WorkbookFactory.create(fis);

		// 3. Write the New Data in new sheet, row, column
		book.createSheet(sheet).createRow(row).createCell(column).setCellValue(data);

		// 4. Convert java understandable into External file
		FileOutputStream fos = new FileOutputStream(excelpath);

		// 5. Call the write method and pass fos reff
		book.write(fos);

		// 6. Close the workbook
		book.close();

		System.out.println("New data Written successfully");

	}

	public static void updateNewdata(String sheet, int row, int column, String data)
			throws EncryptedDocumentException, IOException {

		// 1. Convert External File into Java Undersandable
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
