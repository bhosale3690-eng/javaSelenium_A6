package org.automation.HomeWorkMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LounchingTheinstaUsingGetMEthod
{
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.instagram.com/");
}
}
