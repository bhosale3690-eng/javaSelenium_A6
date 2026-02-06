package org.automation.ParellExceution.copy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Kuldeep 
{
	@Test
	  public void LounchingWikipediaDeatilsKuldeep() 
	  {
		  WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.get("https://en.wikipedia.org/wiki/Kuldeep_Yadav");
		  Reporter.log("Deatils of KULDEEP");

}
}
