package HandlingExcelFile;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadExcelFile1 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		String data = readData("LoginData", 0, 1);
		System.out.println(data);

		WriteData("LoginData_2", 1, 0, "Shanvika");
		updateData("LoginData", 1, 1, "adi");

	}

	public static String readData(String sheet, int row, int column) throws EncryptedDocumentException, IOException {

		// 1.Convert the External file into Java Understandable
		FileInputStream fis = new FileInputStream("./src/test/resources/BasicDetails.xlsx");

		// 2.Create a Work Book using work Book Factory
		Workbook book = WorkbookFactory.create(fis);

		// 3.Read the Data
		String data = book.getSheet(sheet).getRow(row).getCell(column).getStringCellValue();
		System.out.println("Read Data Successfully");
		return data;

	}

	public static void WriteData(String sheet, int row, int column, String data)
			throws EncryptedDocumentException, IOException {

		// 1.Convert the External file into Java Understandable
		FileInputStream fis = new FileInputStream("./src/test/resources/BasicDetails.xlsx");

		// 2.Create a Work Book using work Book Factory
		Workbook book = WorkbookFactory.create(fis);

		// 3.Read the Data
		book.createSheet().createRow(row).createCell(column).setCellValue(sheet);

		// 4.
		FileOutputStream fos = new FileOutputStream("./src/test/resources/BasicDetails.xlsx");

		// 5.
		book.write(fos);
		System.out.println("Write Data Successfully");

		// 6.
		book.close();

	}

	public static void updateData(String sheet, int row, int column, String data)
			throws EncryptedDocumentException, IOException {

		// 1.Convert the External file into Java Understandable
		FileInputStream fis = new FileInputStream("./src/test/resources/BasicDetails.xlsx");

		// 2.Create a Work Book using work Book Factory
		Workbook book = WorkbookFactory.create(fis);

		// 3.Read the Data
		book.getSheet(data).getRow(row).createCell(column).setCellValue(sheet);

		// 4.
		FileOutputStream fos = new FileOutputStream("./src/test/resources/BasicDetails.xlsx");

		// 5.
		book.write(fos);
		System.out.println("update Data Successfully");

		// 6.
		book.close();

	}

}
