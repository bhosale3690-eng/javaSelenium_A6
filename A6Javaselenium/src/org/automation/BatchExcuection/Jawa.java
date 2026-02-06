package org.automation.BatchExcuection;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Jawa 
{
  @Test(priority = 1)
  public void LounchingJawaBicke() 
  {
	     WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.jawayezdimotorcycles.com/pages/service");
	     Reporter.log("lounching jawa bickes");
  }
}
