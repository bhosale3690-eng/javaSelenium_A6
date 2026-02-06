package org.automation.ParellExceution.copy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Jaiswal
{
	@Test
	  public void LounchingWikipediaDeatilsJaiswal() 
	  {
		  WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://en.wikipedia.org/wiki/Yashasvi_Jaiswal");
		  Reporter.log("Deatils of JAISWAL");
}
}
