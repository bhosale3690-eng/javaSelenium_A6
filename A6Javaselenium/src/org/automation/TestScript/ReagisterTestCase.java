package org.automation.TestScript;

import java.time.Duration;

import org.automation.genericUtilities.Flib;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReagisterTestCase
{
   public static void main(String[] args)
   {
	    String url = Flib.getpropertyValue("url");
	    String sheetName = "Register";
	    String gender = Flib.getWorkbookCellValue(sheetName, 1, 0);
	    String fistname = Flib.getWorkbookCellValue(sheetName, 1, 1);
	    String lastname = Flib.getWorkbookCellValue(sheetName, 1, 2);
	    String email = Flib.getWorkbookCellValue(sheetName, 1, 3);
	    String password = Flib.getWorkbookCellValue(sheetName, 1, 4);
	   
	    WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		if(gender.equalsIgnoreCase("male"))
		{
			driver.findElement(By.id("gender-male")).click();
		}
		else 
		{
			driver.findElement(By.id("gender-female")).click();
		}
		driver.findElement(By.id("FirstName")).sendKeys(fistname);
		driver.findElement(By.id("LastName")).sendKeys(lastname);
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
		driver.findElement(By.id("register-button")).click();
		
		
}
}
