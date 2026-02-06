package org.automation.HomeWorkMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class InstagramAutomate 
{
public static WebDriver driver;
	
	@BeforeClass
	public void browserSetUp() 
	{
		String browserName= Flib.getpropertyValue("browser");
		String url = Flib.getpropertyValue("url");
		
		if(browserName.equalsIgnoreCase("chrome")) 
		{
			driver = new ChromeDriver();
		}
		else if(browserName.equalsIgnoreCase("firefox")) 
		{
			driver = new FirefoxDriver();
		}
		else if (browserName.equalsIgnoreCase("edge")) 
		{
			driver = new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	}
	@BeforeMethod
	public void login() 
	{
		String email = Flib.getpropertyValue("email");
		Flib.getpropertyValue("url");
		driver.findElement(By.xpath("//span[text()='Mobile number or email address']")).sendKeys(email);
		
	}
}
