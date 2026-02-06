package org.automation.WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingSendKeysToPerfomLogin2AndCopyPest 
{
  public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.linkText("Log in")).click();
    WebElement emailTextBox = driver.switchTo().activeElement();
    Thread.sleep(1000);
    emailTextBox.sendKeys("bhosale8226@gmail.com",Keys.CONTROL+"a");
    Thread.sleep(1000);
    emailTextBox.sendKeys("bhosale8226@gmail.com",Keys.CONTROL+"c");
    Thread.sleep(1000);
    emailTextBox.sendKeys(Keys.TAB,Keys.CONTROL+"v");
    Thread.sleep(1000);
    emailTextBox.clear();
    emailTextBox.sendKeys(Keys.TAB.CLEAR);
    
    
}
  
}
