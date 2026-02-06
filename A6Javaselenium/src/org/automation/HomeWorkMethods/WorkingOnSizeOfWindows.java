package org.automation.HomeWorkMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingOnSizeOfWindows
{
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.jawayezdimotorcycles.com/");
	// captcring the size using the getszie
	  Dimension size = driver.manage().window().getSize();
	  System.out.println("height"+size.getHeight());
	  System.out.println("wiedth"+size.getWidth());
	  Dimension targetsize = new Dimension(700, 2049);
	  driver.manage().window().setSize(targetsize);
	  System.out.println("height"+targetsize.getHeight());
	  System.out.println("wiedth " + targetsize.getWidth());
	  
}
}
