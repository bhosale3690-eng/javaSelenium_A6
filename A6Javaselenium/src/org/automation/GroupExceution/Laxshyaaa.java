package org.automation.GroupExceution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Laxshyaaa
{
	@Test(groups = {"marathi","laxya"})
	public void lounchingwikipedialaxyadeatils()
   {
		  WebDriver driver= new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://en.wikipedia.org/wiki/Laxmikant_Berde");
		  Reporter.log("LAXMIKANT deatils");

		
	}
  
}
