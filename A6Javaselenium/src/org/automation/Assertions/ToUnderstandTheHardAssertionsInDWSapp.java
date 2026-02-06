package org.automation.Assertions;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ToUnderstandTheHardAssertionsInDWSapp
{
	@DataProvider(name="crendentials")
	public String[][] dataProviderMethod() throws EncryptedDocumentException, IOException
	{	
		FileInputStream fis = new FileInputStream("./TestData1/DWS.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet("invalidcids");
		int rowcount = sheet.getPhysicalNumberOfRows();
		System.out.println(rowcount);
		 int cellcount = sheet.getRow(1).getPhysicalNumberOfCells();
		 System.out.println(cellcount);
		   
		String[][] data = new String [rowcount] [cellcount];
		for(int i =1; i<=rowcount; i++) 
		{
			for(int j=0; j<cellcount; j++) 
			{
				data[i-1] [j]=sheet.getRow(i).getCell(j).toString();
			}
		}
	   return data;
	}	
@Test(dataProvider = "crendentials",dataProviderClass = org.automation.DataProvider.DataProvider1.class)
 public void login(String email,String password) throws InterruptedException
  {  
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://demowebshop.tricentis.com/");
	
	String expectedWellcomePagetitle ="Demo Web Shop";
	//String expectedloginPagetitle ="demo web shop = login";
	
	
	//Assert.assertEquals(driver.getTitle(), expectedWellcomePagetitle,"wellcome page is not displyed");
	Assert.assertEquals(driver.getTitle(), expectedWellcomePagetitle,"Wellocme page is not displyed");
	//driver.findElement(By.id(""))
	
	
	driver.findElement(By.partialLinkText("Log in")).click();
	Thread.sleep(500);
	driver.findElement(By.name("Email")).sendKeys(email);
	Thread.sleep(500);
	driver.findElement(By.name("Password")).sendKeys(password);
	Thread.sleep(500);
	driver.findElement(By.xpath("//input[@value=\"Log in\"]")).click();
	Thread.sleep(100);
	driver.quit();
}
}

