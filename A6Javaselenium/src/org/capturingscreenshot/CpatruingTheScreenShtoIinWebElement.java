package org.capturingscreenshot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class CpatruingTheScreenShtoIinWebElement 
{
     public static void main(String[] args) throws IOException 
     {
    	 LocalDateTime ldt = LocalDateTime.now();
   	  String timestamp = ldt.toString().replace(":", "-");
	  WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://www.flipkart.com/");
	 driver.findElement(By.name("q")).sendKeys("bat foe men");
	 driver.findElement(By.xpath("//button[@type='submit']")).click();
	
	 WebElement product= driver.findElement(By.xpath("//a[contains(@title,'MRF S')]/../.."));
	 File Screenshot = product.getScreenshotAs(OutputType.FILE);
	 File dest= new File("./Errorshots/"+timestamp+"screenshot.png");
	 FileHandler.copy(Screenshot, dest);
	
  }
}
