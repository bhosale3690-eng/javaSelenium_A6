package org.automation.testNGLerning;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class UnderstandingDependesOnMethods 
{
  @Test(priority = 1)
  public void lounchingAmezon () 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.amazon.in/");
  }
  @Test(priority = 2)
  public void lounchingzomato() 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.zomato.com/");
  }
  @Test(priority = 3)
  public void lounchingFlipkart () 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.flipkart.com/");
  }
  @Test(dependsOnMethods = {"lounchingAmezon" , "lounchingFlipkart" , "lounchingzomato"})
  public void lounchingzepto () 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.zepto.com/");
  }
}
