package TestNGpractice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTest {
@Test(dataProvider = "storeData")
public void getData(String Company, String Location)
{
	System.out.println("Company -->" +Company +  "Location -->" + Location);
}
	@DataProvider
	public Object[][] storeData()
	{
		Object[][] obj = new Object[3][2];
		obj[0][0] = "Testyantra";
		obj[0][1] = "Bangalore"	;
		
		obj[1][0] = "Tekpyramid";
		obj[1][1] = "Hyderabad";
		
		obj[2][0] = "Tekmantra";
		obj[2][1] = "California";

		return obj;
	}
}
