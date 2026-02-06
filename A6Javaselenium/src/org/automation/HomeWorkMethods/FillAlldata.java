package org.automation.HomeWorkMethods;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FillAlldata 
{
  public static void main(String[] args)
  {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.partialLinkText("ELECTRONICS")).click();
	driver.findElement(By.partialLinkText("Cell phones")).click();
	WebElement dropdown = driver.findElement(By.id("products-orderby"));
	Select multiselcteddropdown = new Select(dropdown);
	Select select = new Select(dropdown);
	 select.selectByVisibleText("Price: High to Low");  
     driver.findElement(By.xpath("//a[text()='Smartphone']/../..//input[@value='Add to cart']")).click();
     driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
	  
  }
	
    
}

