package org.automation.GroupExceution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Alluarjun 
{
  @Test(groups = {"pan india", "tamil"} )
  public void Wikipediaaluuarjundeatils() 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://en.wikipedia.org/wiki/Allu_Arjun");
	  Reporter.log("allu ajrun deatils");
  }
}
