package org.automation.HomeWorkMethods.HomeWorkBatchExucetion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class DemoWebShopLogin
{
  @Test(priority = 2)
  public void LoginInDemoWebShop() 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://demowebshop.tricentis.com/");
	  driver.findElement(By.xpath("//a[text()='Log in']")).click();
	  driver.findElement(By.id("Email")).sendKeys("amitraj12@gmail.com");
	  driver.findElement(By.id("Password")).sendKeys("amitraj@1234");
	  driver.findElement(By.xpath("//input[@value='Log in']")).click();
	  Reporter.log("Login in Demo WEb Shop");
  }
}
