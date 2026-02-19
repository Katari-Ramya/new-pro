package HandlingExcelFile;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ReadExcelFile_2 {


	

	    public static void main(String[] args) throws EncryptedDocumentException, IOException {
	        String data = readData("LoginData", 0, 1);
	        System.out.println(data);

	        writeData("LoginData", 1, 0, "Shanvika");
	        updateData("LoginData", 1, 1, "Adi");
	    }

	    public static String readData(String sheet, int row, int column) throws EncryptedDocumentException, IOException {
	        FileInputStream fis = new FileInputStream("./src/test/resources/BasicDetails.xlsx");
	        Workbook book = WorkbookFactory.create(fis);

	        String data = book.getSheet(sheet).getRow(row).getCell(column).getStringCellValue();
	        System.out.println("Read Data Successfully");

	        book.close();
	        fis.close();

	        return data;
	    }

	    public static void writeData(String sheet, int row, int column, String data) throws EncryptedDocumentException, IOException {
	        FileInputStream fis = new FileInputStream("./src/test/resources/BasicDetails.xlsx");
	        Workbook book = WorkbookFactory.create(fis);
	        fis.close();

	        Row rowObj = book.getSheet(sheet).getRow(row);
	        if (rowObj == null) {
	            rowObj = book.getSheet(sheet).createRow(row);
	        }

	        rowObj.createCell(column).setCellValue(data);

	        FileOutputStream fos = new FileOutputStream("./src/test/resources/BasicDetails.xlsx");
	        book.write(fos);
	        System.out.println("Write Data Successfully");
	        book.close();
	        fos.close();
	    }

	    public static void updateData(String sheet, int row, int column, String data) throws EncryptedDocumentException, IOException {
	        FileInputStream fis = new FileInputStream("./src/test/resources/BasicDetails.xlsx");
	        Workbook book = WorkbookFactory.create(fis);
	        fis.close();

	        Row rowObj = book.getSheet(sheet).getRow(row);
	        if (rowObj == null) {
	            rowObj = book.getSheet(sheet).createRow(row);
	        }

	        if (rowObj.getCell(column) == null) {
	            rowObj.createCell(column).setCellValue(data);
	        } else {
	            rowObj.getCell(column).setCellValue(data);
	        }

	        FileOutputStream fos = new FileOutputStream("./src/test/resources/BasicDetails.xlsx");
	        book.write(fos);
	        System.out.println("Update Data Successfully");
	        book.close();
	        fos.close();
	    }
	}



