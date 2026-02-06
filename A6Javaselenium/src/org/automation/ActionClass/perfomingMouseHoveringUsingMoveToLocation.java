package org.automation.ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class perfomingMouseHoveringUsingMoveToLocation 
{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		   WebElement electronicslink = driver.findElement(By.partialLinkText("ELECTRONICS"));
		   
		   Actions actions = new Actions(driver);
		   actions.moveToElement(electronicslink).perform();
		   
		 actions.moveByOffset(508, 286).perform();
		 Thread.sleep(2000);
         actions.moveByOffset( 376 - 508, 286 - 291).perform();
       
	}
	}


