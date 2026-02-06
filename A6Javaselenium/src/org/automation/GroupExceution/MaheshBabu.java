package org.automation.GroupExceution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class MaheshBabu 
{
	@Test(groups = {"TFI", "telgu"} )
	  public void Wikipediamaheshbabudeatils() 
	  {
		  WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://en.wikipedia.org/wiki/Mahesh_Babu");
		  Reporter.log("MAHESH BABAU deatils" ,true);
	  }


}
