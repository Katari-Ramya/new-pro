package HandlingExcelFile;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import net.bytebuddy.implementation.bytecode.ByteCodeAppender.Size;

public class ReadMultipleData {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		readDataSpecificRow("RegisterData", 1);
		// readDataSpecificColumn("RegisterData", 1);

	}

	public static void readDataSpecificRow(String sheet, int row) throws EncryptedDocumentException, IOException {

		// 1.Convert the External file into Java Understandable
		FileInputStream fis = new FileInputStream("./src/test/resources/BasicDetails.xlsx");

		// 2.Create a Work Book using work Book Factory
		Workbook book = WorkbookFactory.create(fis);

		// 3.Fetch the Last Column Number
		int lastrowno = book.getSheet(sheet).getRow(row).getLastCellNum();
		System.out.println(lastrowno);

		// 4.Read the one Specific Data
		for (int i = 0; i < lastrowno; i++) {

			String data = book.getSheet(sheet).getRow(row).getCell(i).getStringCellValue();
			System.out.println(data);

			// 3.Fetch the last row number
			lastrowno = book.getSheet("RegisterData").getLastRowNum();

		}
	}
	
	  public static void readDataSpecificColumn(String sheet, int column, char[] lastrowno) throws
	  EncryptedDocumentException, IOException {
	  
	  // 1.Convert the External file into Java Understandable FileInputStream fis =
	  FileInputStream fis = new FileInputStream("./src/test/resources/BasicDetails.xlsx");
	  
	  // 2.Create a Work Book using work Book Factory Workbook book =
	  Workbook book = WorkbookFactory.create(fis);
	  
	  // 3.Fetch the Last Column Number int lastrowno =
	  book.getSheet(sheet).getLastRowNum(); System.out.println(lastrowno);
	  
	  // 4.Read the one Specific Data 
		/*
		 * for (int i = 1; i<=; i++) {
		 * 
		 * String data =
		 * book.getSheet(sheet).getRow(i).getCell(column).getStringCellValue();
		 * System.out.println(data);
		 * 
		 * }
		 */
	  }
	 

}
