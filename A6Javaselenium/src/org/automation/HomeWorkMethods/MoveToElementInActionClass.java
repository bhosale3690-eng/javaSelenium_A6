package org.automation.HomeWorkMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElementInActionClass 
{
  public static void main(String[] args) {
	 WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://www.amazon.in/");
	 driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
	   WebElement moblies = driver.findElement(By.xpath("//a[text()='Mobiles']"));
	   Actions actions = new Actions(driver);
	   actions.moveToElement(moblies).click().perform();
}
}
