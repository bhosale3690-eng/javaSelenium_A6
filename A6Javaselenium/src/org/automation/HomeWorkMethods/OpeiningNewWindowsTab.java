package org.automation.HomeWorkMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpeiningNewWindowsTab
{
 public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	driver.manage().window().maximize();
	Thread.sleep(3000);
	// new tab open
	driver.switchTo().newWindow(WindowType.TAB);
	driver.get("https://www.instagram.com/");
	// new window open
	Thread.sleep(2000);
	driver.switchTo().newWindow(WindowType.WINDOW);
	driver.get("https://www.whatsapp.com/?lang=en");
	
}
}
