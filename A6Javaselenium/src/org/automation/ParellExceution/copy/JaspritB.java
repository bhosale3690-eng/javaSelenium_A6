package org.automation.ParellExceution.copy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class JaspritB
{
  @Test
  public void LounchingWikipediaDeatilsJasprit() 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://en.wikipedia.org/wiki/Jasprit_Bumrah");
	  Reporter.log("Deatils of JASPRIT ");
  }
}
