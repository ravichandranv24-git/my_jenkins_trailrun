package TestNGpractice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class StoreDPDataTest {
	
	@DataProvider(name = "credential")
	public Object[][] credential()
	{
		Object[][] obj = new Object[2][2];
		
		obj[0][0] = "admin";
		obj[0][1] = "admin";
		
		obj[1][0] = "admin";
		obj[1][1] = "password";
		
		return obj;
	}

	@DataProvider(name = "store_products")
	public Object[][] products()
	{
		Object[][] obj = new Object[3][2];
		
		obj[0][0] = "iphone";
		obj[0][1] = 60000;
		
		obj[1][0] = "samsumg";
		obj[1][1] = 40000;
		
		obj[2][0] = "Onepluse";
		obj[2][1] = 30000;
	
		return obj;
	}
	
	@DataProvider
	public Object[][] excelData() throws EncryptedDocumentException, IOException 
	{
	FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Testdata1.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet("dataprovider");
	int rowcount = sh.getLastRowNum()+1;
	int celCount = sh.getRow(0).getLastCellNum();
	
	Object[][] obj = new Object[rowcount][celCount];
	
	for(int i=0; i<rowcount ;i++)
	{
		for(int j=0; j<celCount; j++)
		{
			obj[i][j] = sh.getRow(i).getCell(j).getStringCellValue();
		}
	}
	
	return obj;
	}
}

