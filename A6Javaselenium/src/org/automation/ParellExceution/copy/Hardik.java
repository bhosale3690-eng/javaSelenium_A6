package org.automation.ParellExceution.copy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Hardik
{
	@Test
	  public void LounchingWikipediaDeatilsHardik() 
	  {
		  WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://en.wikipedia.org/wiki/Hardik_Pandya");
		  Reporter.log("Deatils of HARDIK");
}
}
