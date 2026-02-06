package org.automation.WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingSendKeysToPerfomLogin 
{
  public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.linkText("Log in")).click();
	 WebElement emailTextBox = driver.switchTo().activeElement();
	 emailTextBox.sendKeys("bhosale3690@gmail.com",Keys.TAB, "Akshay@1234", Keys.ENTER);
	 
	 driver.findElement(By.linkText("Log in")).click();
	 WebElement emailTextBox2 = driver.switchTo().activeElement();
	emailTextBox.sendKeys("bhosale3690@gmail.com",Keys.CONTROL+"a",Keys.TAB);
	//emailTextBox.sendKeys("bhosale3690@gmail.com",Keys.CONTROL+"c");
	//emailTextBox.sendKeys("bhosale3690@gmail.com",Keys.CONTROL+"x");	 
}
}
