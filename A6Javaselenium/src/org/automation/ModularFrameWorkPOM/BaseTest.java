package org.automation.ModularFrameWorkPOM;

import java.time.Duration;

import org.automation.HomeWorkMethods.Flib;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	public static WebDriver driver;
	
	@BeforeClass
	public void browserSetUp()
	{
		WebDriver driver = new ChromeDriver();
		String browserName = Flib.getpropertyValue("Chrome");
		String url= Flib.getpropertyValue("url");
		
		if(browserName.equalsIgnoreCase("Chrome"))
		{
		driver=new ChromeDriver();
		}
		
		else if(browserName.equalsIgnoreCase("firefox")) {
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
			
			BasePage bp = new BasePage(driver);
			bp.getLoginlink().click();
			
			LoginPage lp = new LoginPage(driver);
			lp.getLoginEmailTextBox().sendKeys(email);
			lp.getLoginPasswordTextBox().sendKeys(password);
			lp.getLoginButton().click();
			
		}
		
		@AfterMethod
		public void logout()
		{
			BasePage bp = new BasePage(driver);
			bp.getLogoutLink().click();
		}
		
		
		@AfterClass
		public void browserTearDown()
		{
			driver.quit();
		}	
		
}