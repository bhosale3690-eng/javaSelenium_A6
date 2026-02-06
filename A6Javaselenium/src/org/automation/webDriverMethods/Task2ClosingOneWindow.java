package org.automation.webDriverMethods;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2ClosingOneWindow {
	public static void main(String[] args) throws InterruptedException {
		
		String expectedUrl = "https://www.royalenfield.com/in/en";
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		// window 1
		driver.get("https://www.kawasaki-india.com/");
		
		// window 2
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.royalenfield.com/in/en");
		
		// window 3
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.triumphmotorcycles.in/");
		
		
		Set<String> allWindowsIds = driver.getWindowHandles();
		
		for(String winId : allWindowsIds){
			
			driver.switchTo().window(winId);
			Thread.sleep(2000);
			
			// 
			String actualTitle = driver.getCurrentUrl();
			
			if(actualTitle.contains(expectedUrl)) {
				
			}
			else {
				driver.close();
			}
		}
		
	}
}