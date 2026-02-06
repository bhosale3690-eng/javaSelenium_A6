package org.automation.DropDownSelect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformingDragAndDrop2
{
  public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("file:///C:/Users/HP/Downloads/DragDrop.html");
	 
	   WebElement box1 = driver.findElement(By.id("box1"));
	   WebElement drop1 = driver.findElement(By.id("box101"));
	   
	   WebElement box2 = driver.findElement(By.id("box2"));
	   WebElement drop2 = driver.findElement(By.id("box102"));
	   
	   WebElement box3 = driver.findElement(By.id("box3"));
	   WebElement drop3 = driver.findElement(By.id("box103"));

	   
	   WebElement box4 = driver.findElement(By.id("box4"));
	   WebElement drop4 = driver.findElement(By.id("box104"));

	   
	   WebElement box5 = driver.findElement(By.id("box5"));
	   WebElement drop5 = driver.findElement(By.id("box105"));

	   WebElement box6 = driver.findElement(By.id("box6"));
	   WebElement drop6 = driver.findElement(By.id("box106"));
	   
	   WebElement box7 = driver.findElement(By.id("box7"));
	   WebElement drop7 = driver.findElement(By.id("box107"));

      
	   Actions actions = new Actions(driver);
	   
	   actions.dragAndDrop(box1, drop1).perform();
	   actions.dragAndDrop(box2, drop2).perform();
	   actions.dragAndDrop(box3, drop3).perform();
	   actions.dragAndDrop(box4, drop4).perform();
	   actions.dragAndDrop(box5, drop5).perform();
	   actions.dragAndDrop(box6, drop6).perform();
	   actions.dragAndDrop(box7, drop7).perform();

}
}
