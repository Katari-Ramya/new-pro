package Practice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class HandlingExcelFile {
	static Workbook book;
	static FileInputStream fis;

	public static void main(String[] args) {

		String data = readSingleData();
		System.out.println(data);
	}

	public static String readSingleData() {
		// Convert External Resources into java Understandable
		
		try {
			fis = new FileInputStream("./src/test/resources/BasicDetails.xlsx");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// create workbook using workbook Factory

		try {
			book = WorkbookFactory.create(fis);
		} catch (EncryptedDocumentException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// Read the data
		String data = book.getSheet("RegisterData").getRow(0).getCell(0).getStringCellValue();
		return data;
	}
}
