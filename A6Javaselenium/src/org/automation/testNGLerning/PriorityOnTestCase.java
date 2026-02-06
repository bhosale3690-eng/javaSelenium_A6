package org.automation.testNGLerning;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PriorityOnTestCase 
{
	String url = "https://demowebshop.tricentis.com/";
	String gender = "male";
	String fistName = "amit";
	String lastName = "raj";
	String email = "amitraj12@gmail.com";
	String password = "amitraj@1234";
   @Test(priority = 1)
   public void register()
   {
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
		driver.findElement(By.id("FirstName")).sendKeys(fistName);
		driver.findElement(By.id("LastName")).sendKeys(lastName);
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
		driver.findElement(By.id("register-button")).click();

	   
   }
   @Test(priority = 2 , invocationCount = 4, threadPoolSize = 4)
   public void login() 
   {
	   WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();	
   }
}
