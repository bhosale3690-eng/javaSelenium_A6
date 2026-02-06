package org.automation.WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FecthingTheColorOfErrorMassge 
{
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.className("ico-login")).click();
	driver.switchTo().activeElement().sendKeys("abs");
	driver.findElement(By.xpath("//input[@value='Log in']")).click();
      WebElement ErrorMassage = driver.findElement(By.xpath("//span[text()='Please enter a valid email address.']"));
      System.out.println("color"+ ErrorMassage.getCssValue("color"));
	
}
}
