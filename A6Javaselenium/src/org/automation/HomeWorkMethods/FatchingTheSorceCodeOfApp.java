package org.automation.HomeWorkMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FatchingTheSorceCodeOfApp 
{
 public static void main(String[] args) {
	WebDriver driver= new ChromeDriver();
	driver.get("https://www.titan.co.in/");
	  String sourcecode = driver.getPageSource();
	  System.out.println(sourcecode);
}
}
