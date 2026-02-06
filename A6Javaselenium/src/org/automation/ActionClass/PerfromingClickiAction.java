package org.automation.ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerfromingClickiAction
{
    public static void main(String[] args) 
    {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.reliancedigital.in/");
		   WebElement button = driver.findElement(By.xpath("//button[@class=\"No thanks\"]"));
		 // button.click();// web element click()
		   
		   Actions actions = new Actions(driver);
		   
		   //actions.click(button).click().perform();//click(webelement) from actions
		   actions.moveToElement(button).pause(200).click().perform();//moving click() from action
	}
    
}
