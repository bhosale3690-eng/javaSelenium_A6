package org.automation.HomeWorkMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShopperStackPractice
{
  public static void main(String[] args) 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  driver.get("https://shoppersstack.com/");
	  driver.findElement(By.xpath("//button[text()='Login']")).click();
      driver.findElement(By.xpath("//span[text()='Create Account']")).click();	  
}
}
