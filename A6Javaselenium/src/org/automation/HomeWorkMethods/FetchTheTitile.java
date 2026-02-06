package org.automation.HomeWorkMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchTheTitile
{
  public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.royalenfield.com/in/en/home/");
	   String title = driver.getTitle();
	   System.out.println(title);
}
}
