package org.automation.testNGLerning;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class UnderstandungPriorityInTestNG
{
  @Test(priority = 4)
  public void launchingkalakifashion() 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://in.kalkifashion.com/");
  }
  @Test(priority = -1, enabled = false)
  public void launchingpurple() 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.purplle.com/");
  }
  @Test
  public void launchingroyalenfiled() 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.royalenfield.com/in/en/home/");
  }


}
