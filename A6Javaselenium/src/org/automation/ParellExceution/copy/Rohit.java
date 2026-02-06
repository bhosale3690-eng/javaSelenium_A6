package org.automation.ParellExceution.copy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Rohit
{
	@Test
	  public void LounchingWikipediaDeatilsRohit() 
	  {
		  WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://en.wikipedia.org/wiki/Rohit_Sharma");
		  Reporter.log("Deatils of ROHIT");
}
}
