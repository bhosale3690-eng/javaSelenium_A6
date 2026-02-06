package org.automation.webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingWindowManagingMethods 
{
   public static void main(String[] args) throws InterruptedException
   {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.suzukimotorcycle.co.in/");
	// to maximize the browser
	driver.manage().window().maximize();
	Thread.sleep(3000);
	// to open browser in fullscrenn the 				
	driver.manage().window().fullscreen();
	Thread.sleep(3000);
	// to open browser in minimize the
	driver.manage().window().minimize();
	   
}
}
