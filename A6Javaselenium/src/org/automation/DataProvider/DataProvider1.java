package org.automation.DataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider1 {
	
	@DataProvider(name="crendentials")
	public String[][] dataProviderMethod()
	{	
		String[][] data= {{"qspider@gmail.com","qspider@123"},
				          {"Jspider@yahoo.com","jsPiDeR@456"},
				          {"jsPiDeR@456","PY-spider@789"} 
				          };
		return data;
	}
	
	
	

@Test(dataProvider = "crendentials",dataProviderClass = org.automation.DataProvider.DataProvider1.class)
 public void login(String email,String password) throws InterruptedException
  {  
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://demowebshop.tricentis.com/");
	
	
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