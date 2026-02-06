package org.automation.GroupExceution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class SRK 
{
	@Test(groups = {"pan india", "bollywood"} )
	  public void Wikipediasrkdeatils() 
	  {
		  WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://en.wikipedia.org/wiki/Shah_Rukh_Khan");
		  Reporter.log("srk deatils" ,true);
	  }
	}


