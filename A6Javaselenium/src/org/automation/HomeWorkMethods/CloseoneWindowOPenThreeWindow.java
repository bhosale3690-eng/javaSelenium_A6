package org.automation.HomeWorkMethods;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseoneWindowOPenThreeWindow 
{
	String expectedUrl = "https://www.tcs.com/";
 public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	//window 1
	 driver.get("https://www.microsoft.com/en-in");
	 
	 // window 2
	driver.switchTo().newWindow(WindowType.WINDOW);
	driver.get("https://www.tcs.com/");
	
	//window 3
	driver.switchTo().newWindow(WindowType.WINDOW);
	driver.get("https://www.titan.co.in/");
	
	  Set<String> allwindowId = driver.getWindowHandles();
	  for( String  winid  :allwindowId){
		  
		  driver.switchTo().window(winid);
		  Thread.sleep(2000);
		  
		 String expectedUrl = driver.getCurrentUrl();
		 if(expectedUrl.contains(expectedUrl)){	 
		 }
		 else {
			 driver.close();
		 }
		 
		 
		  
	  }
	
}
}
