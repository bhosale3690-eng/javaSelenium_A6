package org.automation.webDriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingSizeofAbrowser
{
  public static void main(String[] args) 
  {
	WebDriver driver = new ChromeDriver();
	driver.get("https://shariefbhai.com/");
	// capturing the size	
	Dimension size = driver.manage().window().getSize();
	System.out.println(size);
	System.out.println("Hight: "+size.getHeight());
	System.out.println("Hight: "+size.getWidth());
	// new size to be creted of browser
	Dimension trgetsize= new Dimension(650, 650);
	driver.manage().window().setSize(trgetsize);	
}
}
