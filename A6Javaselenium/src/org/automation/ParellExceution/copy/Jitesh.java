package org.automation.ParellExceution.copy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Jitesh
{
	@Test
	  public void LounchingWikipediaDeatilsJitesh() 
	  {
		  WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://en.wikipedia.org/wiki/Jitesh_Sharma");
		  Reporter.log("Deatils of JITESH");
}
}


