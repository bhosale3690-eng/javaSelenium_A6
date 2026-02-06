package org.automation.HomeWorkMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingWindowHandaleUsingGetWindowHandale
{
  public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.rolls-roycemotorcars.com/en_GB/home.html");
	   String windowid = driver.getWindowHandle();
	   System.out.println(windowid);
}
}
