package org.automation.GroupExceution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Vicky 
{
	@Test(groups = {"pan india", "bollywood"} )
	  public void Wikipediavickydeatils() 
	  {
		  WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://en.wikipedia.org/wiki/Vicky_Kaushal");
		  Reporter.log("VICKY deatils" ,true);
	  }
	}

