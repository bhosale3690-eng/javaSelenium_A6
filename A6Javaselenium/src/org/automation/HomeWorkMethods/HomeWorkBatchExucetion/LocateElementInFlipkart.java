package org.automation.HomeWorkMethods.HomeWorkBatchExucetion;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class LocateElementInFlipkart
{
  @Test(priority = 1)
  public void LoceatingElementInFlipkart() 
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.flipkart.com/");
	  driver.findElement(By.name("q")).sendKeys("puma shouse for men",Keys.ENTER);
	  driver.findElement(By.xpath("//a[text()='Rungryp Sneakers For Men']")).click();
	  
	  Reporter.log(" ElementLocate In Flipkart Web Applicaion");
  }
}
