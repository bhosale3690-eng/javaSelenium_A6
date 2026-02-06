package org.automation.HomeWorkMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UndestandingQuitandCloseMethodeWEX1
{
 public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.amazon.in/minitv/search");
	// tab 01
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com/");
	// tab 02
	driver.manage().window().maximize();
	driver.get("https://bombaysweetshop.com/");
	// tab 03
	driver.manage().window().maximize();
	driver.get("https://www.bikewale.com/");
    // for obesvation
	Thread.sleep(3000);
	driver.close();
	// closing all tab
	driver.quit();
	
	
	
}
}
