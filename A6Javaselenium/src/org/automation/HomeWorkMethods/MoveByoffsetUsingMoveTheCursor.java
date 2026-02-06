package org.automation.HomeWorkMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveByoffsetUsingMoveTheCursor
{
  public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.amazon.in/");
	driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
	  WebElement customer = driver.findElement(By.xpath("Customer Service"));
	  Actions actions = new Actions(driver);
	  actions.moveByOffset(-221, -375).click().perform();
	  
	  
}
}
