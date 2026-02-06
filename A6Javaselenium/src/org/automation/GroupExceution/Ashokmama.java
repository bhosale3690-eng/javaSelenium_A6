package org.automation.GroupExceution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Ashokmama 
{
	@Test(groups = {"pan india ", "marathi"} )
	  public void Wikipediaashokmamadeatils() 
	  {
		  WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://en.wikipedia.org/wiki/Ashok_Saraf");
		  Reporter.log("ASHOK MAMA deatils" ,true);
	  }


}


