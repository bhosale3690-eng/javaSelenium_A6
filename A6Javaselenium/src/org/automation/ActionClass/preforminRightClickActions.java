package org.automation.ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class preforminRightClickActions 
{
  public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.ilovepdf.com/");
	WebElement compresspdf = driver.findElement(By.linkText("COMPRESS PDF"));
	Actions actions = new Actions(driver);
	
	//actions.contextClick(compresspdf).perform();
	
	actions.moveToElement(compresspdf).contextClick().perform();
	
}
}
