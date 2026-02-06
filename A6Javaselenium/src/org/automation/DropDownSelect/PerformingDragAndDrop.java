package org.automation.DropDownSelect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformingDragAndDrop 
{
     public static void main(String[] args) throws InterruptedException {
	 WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://demoqa.com/");
	 WebElement diagable = driver.findElement(By.xpath("//span[text()='Dragabble']"));
	 WebElement droppale = driver.findElement(By.xpath("//span[text()='Droppable']"));
	 Thread.sleep(4000);
	
	 Actions actions = new Actions(driver);
     actions.dragAndDrop(diagable, droppale).perform();			
}
}
