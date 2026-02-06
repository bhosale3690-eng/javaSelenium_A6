package org.automation.HomeWorkMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TomanageWindowsUsingManageWindowsMethod 
{
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.jawayezdimotorcycles.com/");
	// to maximize the web
	driver.manage().window().maximize();
	// to fullscreen windows
	driver.manage().window().fullscreen();
	// to minimize windows
	driver.manage().window().minimize();
	
}
}
