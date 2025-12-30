package TestNGpractice;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;


public class HardAssertTest {

	@Test
	public void m1()
	{
		String exp = "vtiger";
//	String exp = "vtiger CRM 5 - Commercial Open Source CRM";
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("http://localhost:8888");
	String title = driver.getTitle();
	Assert.assertEquals(title,exp);   //make sureif this line doest execute further lines wont execute
//	Assert.assertTrue(title.startsWith(exp));
	//System.out.println("title");
	}

	@Test
	public void m2()
	 {
		System.out.println("-----step-1------"); 
		System.out.println("-----step-2------");
	//	Assert.assertEquals("A", "B");					//actual expecting "A" but expected "B"it produces exception
		Assert.assertEquals("A", "B" ,"executing B value from method m1 ");
		System.out.println("-----step-3------"); 
		System.out.println("-----step-4------"); 
	 }
	@Test
	public void m3()
	 {
		int a = 10;
		System.out.println("-----step-5------"); 
		System.out.println("-----step-6------");
		Assert.assertNull(a);
//		Assert.assertNotNull(a);
		System.out.println("-----step-7------"); 
		System.out.println("-----step-8------"); 
	 }


}
