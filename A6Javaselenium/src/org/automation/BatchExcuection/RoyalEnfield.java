package org.automation.BatchExcuection;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class RoyalEnfield 
{
  @Test(priority = 2)
  public void LounchingRoyalEmfield() 
  {
	  WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.royalenfield.com/in/en/home/");
	  Reporter.log("lounching Royal Enfield  bickes");

  }
  @Test(priority = 3)
  public void LounchingRoyalEmfieldHimalaya() 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.bikewale.com/royalenfield-bikes/himalayan/");
	  Reporter.log("lounching Royal Enfield Himalaya  bickes");

  }

  
}
