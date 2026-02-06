package org.automation.TestNGFrameWork;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseTest
{
public static WebDriver driver;
	
	@BeforeClass
	public void browserSetUp()
	{   
		String browserName = Flib.getpropertyValue("Chrome");
		String url= Flib.getpropertyValue("url");
		
		if(browserName.equalsIgnoreCase("Chrome"))
		{
		driver=new ChromeDriver();
		}
		
		else if(browserName.equalsIgnoreCase("Firefox")) {
			driver=new FirefoxDriver();
		}
		
		else if(browserName.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);	
		}
		
		@BeforeMethod
		public void login()
		{
			String email = Flib.getpropertyValue("email");
			String password = Flib.getpropertyValue("password");
			driver.findElement(By.linkText("Log in")).click();;
			driver.findElement(By.id("Email")).sendKeys(email);;
			driver.findElement(By.id("Password")).sendKeys(password);;
			driver.findElement(By.xpath("//input[@value='Log in']")).click();
		}
		
		@AfterMethod
		public void logout()
		{
			driver.findElement(By.linkText("Log out")).click();
		}
		
		@AfterClass
		public void browserTearDown()
		{
			//driver.quit();
		}	
		
}

