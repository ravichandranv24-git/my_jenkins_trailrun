package TestNGpractice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertTest {
	@Test
	public void m1()
	{
		SoftAssert sa = new SoftAssert();
		System.out.println("-----step-1-----");
		System.out.println("-----step-2-----");
		sa.assertEquals("A", "B");
		sa.assertAll();
		System.out.println("-----step-3-----");
		System.out.println("-----step-4-----");
		}
	
	@Test
	public void m2()
	{
		int a = 10;
		SoftAssert sa = new SoftAssert();
		System.out.println("-----step-1-----");
		System.out.println("-----step-2-----");
		
		sa.assertNull(a);
		System.out.println("-----step-3-----");
		System.out.println("-----step-4-----");
		sa.assertAll();
		}
	

}
