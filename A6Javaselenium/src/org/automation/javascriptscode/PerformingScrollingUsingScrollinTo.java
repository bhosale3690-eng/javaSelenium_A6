package org.automation.javascriptscode;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PerformingScrollingUsingScrollinTo 
{
 public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.ferrerorocher.com/in/en/");
	
	JavascriptExecutor jse = (JavascriptExecutor) driver;
	jse.executeScript("window.scrollTo(0,1000) ");
	Thread.sleep(3000);
	jse.executeScript("window.scrollTo(0,2000)");
	
}
}
