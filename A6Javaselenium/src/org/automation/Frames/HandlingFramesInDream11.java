package org.automation.Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFramesInDream11
{
  public static void main(String[] args) throws InterruptedException
  {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  driver.get("https://www.dream11.com/fantasy-sports");
	  //3.using frame (webElement frameElement)
	  WebElement framElement = driver.findElement(By.id("send-sms-iframe"));
	  driver.switchTo().frame(framElement);
	  driver.findElement(By.id("regEmail")).sendKeys("9021671759");
	  Thread.sleep(3000);
	  driver.findElement(By.id("regUser")).click();
	  //4. defaultcontent();
	  // used to bring cotrol back to main page of defalut content
	  driver.switchTo().defaultContent();
	  driver.findElement(By.linkText("Industry Overview")).click();
	  
}
}
