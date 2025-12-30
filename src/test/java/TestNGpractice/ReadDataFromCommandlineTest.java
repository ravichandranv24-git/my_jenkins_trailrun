package TestNGpractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ReadDataFromCommandlineTest {
	
	@Test
	public void cmdLine()
	{
		//TO READ the data from cmd line
		String BROWSER = System.getProperty("browser");
		String URL = System.getProperty("url");
		String USERNAME = System.getProperty("username");
		String PASSWORD = System.getProperty("password");
		
		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
		
	WebDriver	driver =new ChromeDriver();
	driver.get(URL);
	System.out.println(driver.getTitle());
	
		
	}
	

}
