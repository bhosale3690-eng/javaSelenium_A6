package org.automation.javascriptscode;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PerformingClickingActionIUsingJavaScriptCodes 
{
	public static void main(String[] args) throws InterruptedException
	{
		  WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  driver.get("http://omayo.blogspot.com/");
		     WebElement raidobutton = driver.findElement(By.id("radio1"));
		     WebElement textbox = driver.findElement(By.id("tb2"));
		     JavascriptExecutor jse = (JavascriptExecutor) driver;
		     jse.executeScript("arguments[0].scrollIntoView(true)",raidobutton);
		     jse.executeScript("arguments[0].click()",textbox);
		     Thread.sleep(2000);
		     jse.executeScript("arguments[0].value='akshay'",textbox);
		     

	
	}
 
}
