package org.automation.ParellExceution.copy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Dhoni 
{
  @Test
  public void LounchingWikipediaDeatilsDhoni() 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://en.wikipedia.org/wiki/MS_Dhoni");
	  Reporter.log("Deatils of DHONI");

  }
}
