package org.automation.HomeWorkMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Task 
{
  public static void main(String[] args) 
   {
	  WebDriver driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
	  driver.get("https://www.stayvista.com/");
	 
	  WebElement button = driver.findElement(By.xpath("//button[text()='Allow']"));
	  driver.navigate().refresh();

	 driver.findElement(By.xpath("//img[@alt='close-btn']")).click();
	 driver.navigate().refresh();
	 WebDriverWait explicitWait =  new WebDriverWait(driver,Duration.ofSeconds(15));
	  Actions action = new Actions(driver);
	  action.moveToElement(button).click();

	  explicitWait.until(ExpectedConditions.elementToBeClickable(button));
      button.click();
      
}  
}
