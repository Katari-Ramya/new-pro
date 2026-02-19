package Launch_Browser;

import java.util.Scanner;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LaunchBrowser_UserChoice1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Browser Name:");
		String BrowserName = sc.nextLine().toLowerCase();
		if(BrowserName.equals("chrome"))
		{
			new ChromeDriver();
		}
		else if(BrowserName.equals("edge"))
		{
			new EdgeDriver();
		}
		else if(BrowserName.equals("firefox"))
		{
			new FirefoxDriver();
		}
		else
		{
			System.out.println("Please Enter Valid Browser Name");
		}
		sc.close();

	}

}
