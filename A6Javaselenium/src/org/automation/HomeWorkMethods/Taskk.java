package org.automation.HomeWorkMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Taskk 
{
	public static void main(String[] args) 
	   {
		  WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  driver.get("https://www.stayvista.com/");
		  driver.findElement(By.xpath("//button[contains(text(),'do it later')]")).click();
		  driver.findElement(By.id("city-page-autocomplete")).sendKeys("mumbai");
		  driver.findElement(By.id("check-in-date-desktop")).sendKeys("12-08-2026");
		  driver.findElement(By.xpath("//span[text()='Check-out']/..//div[text()='Select Date']")).sendKeys("15-09-2026");
		  driver.findElement(By.xpath("//div[text()='SEARCH']")).click();
		  
	   }
}
