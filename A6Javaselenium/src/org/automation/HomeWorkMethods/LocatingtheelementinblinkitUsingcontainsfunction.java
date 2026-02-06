package org.automation.HomeWorkMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingtheelementinblinkitUsingcontainsfunction
{
  public static void main(String[] args) throws InterruptedException 
  {
	  
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://blinkit.com/");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[@class=\"btn location-box mask-button\"]")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//div[text()='Yojana Poultry Power White Eggs - 6 pcs']")).click();
	
  }
}
