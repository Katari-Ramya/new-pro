
package HandlingExcelFile;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadExcelTryCatch {
	static FileInputStream fis;

	static Workbook book;

	public static void main(String[] args) {
		String data = readsingledata();
		System.out.println(data);
	}

	public static String readsingledata() {
		// 1.convert External file into java Understandable
		try {
			fis = new FileInputStream("./src/test/resources/SeleniumBatchM14.xlsx");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// 2.create an workbook using WorkBookfactory
		try {
			book = WorkbookFactory.create(fis);
		} catch (EncryptedDocumentException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// 3.Read the data
		String data = book.getSheet("BasicDetails").getRow(0).getCell(0).getStringCellValue();

		return data;

	}

}
