package org.automation.webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class usingnavgationMethods
{
 public static void main(String[] args) throws InterruptedException 
 {
	   WebDriver driver  = new ChromeDriver();
	   driver.get("https://www.flipkart.com/");
	   Thread.sleep(2000); 
	   //to navigate back to flipkart
	   driver.get("https://www.zeptonow.com/");
	   Thread.sleep(2000);
	   //to navigate back to zepto
	   driver.navigate().back();
	   Thread.sleep(2000);
	   //to reload or refresh zepto
	   driver.navigate().refresh();
	   Thread.sleep(2000);
	   driver.navigate().forward();	   
	   
}
}
