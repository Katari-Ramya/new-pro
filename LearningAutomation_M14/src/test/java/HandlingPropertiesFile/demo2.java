package HandlingPropertiesFile;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class demo2 {

	public static void main(String[] args) throws IOException {
		System.out.println(readData("url"));
		System.out.println(readData("username"));
		System.out.println(readData("password"));

		writedata("Batchcode", "M14", "Batchcode Update...!!!");
	}

	public static String readData(String key) throws IOException {
		// 1.Convert the Extenal File Into Java UnderStandable
		FileInputStream fis = new FileInputStream("./src/test/resources/Commondata.Properties");

		// 2. Crate an object for Properties class
		Properties propertyobj = new Properties();
		// 3.Load all the Properties
		propertyobj.load(fis);
		// 4.Read/Fetch the data
		String data = propertyobj.getProperty(key);

		return data;
	}

	public static void writedata(String newkey, String newdata, String message) throws IOException {
		// 1.Convert the Extenal File Into Java UnderStandable
		FileInputStream fis = new FileInputStream("./src/test/resources/commondata.properties");

		// 2. Crate an object for Properties class
		Properties propertyobj = new Properties();
		// 3.Load all the Properties
		propertyobj.load(fis);
		// 4. Put the new data in properties file
		propertyobj.put(newkey, newdata);
		// 5.Convert the java understandable into External File
		FileOutputStream fos = new FileOutputStream("./src/test/resources/commondata.properties");

		// 6.Store the new Data write Message
		propertyobj.store(fos, message);

	}
}
