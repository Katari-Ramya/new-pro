package Launch_Browser;

import java.util.Scanner;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LaunchBrowser_UserChoice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Browser Name:");
		String BrowserName = sc.nextLine();
		if(BrowserName.equalsIgnoreCase("chrome"))
		{
			new ChromeDriver();
		}
		else if(BrowserName.equalsIgnoreCase("edge"))
		{
			new EdgeDriver();
		}
		else if(BrowserName.equalsIgnoreCase("firefox"))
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
