package org.automation.webDriverMethods;

import java.awt.Window;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchingControlToAnewTabORnewWindo 
{
  public static void main(String[] args)
  {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.bikewale.com/best-sports-bikes-in-india/");
	// to open a new tab
	driver.switchTo().newWindow(WindowType.TAB);
	driver.get("https://www.triumphmotorcycles.in/");
	// to open a new window
	driver.switchTo().newWindow(WindowType.WINDOW);
	driver.get("https://www.royalenfield.com/in/en/home/");
	driver.switchTo().newWindow(WindowType.TAB);
	driver.get("https://www.bmw-motorrad.in/en/models/modeloverview.html");
	
}
}
