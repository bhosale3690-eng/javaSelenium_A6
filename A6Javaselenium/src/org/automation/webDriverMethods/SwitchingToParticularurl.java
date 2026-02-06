package org.automation.webDriverMethods;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchingToParticularurl
{
	public static void main(String[] args) throws InterruptedException 
	  {
		String expectedUrl = "https://www.rolex.com/";
	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.flipkart.com/watches/pr?sid=r18");
	    String parentWidow = driver.getWindowHandle();
	    System.out.println(parentWidow);
	    driver.switchTo().newWindow(WindowType.TAB);
	    driver.switchTo().newWindow(WindowType.WINDOW);
	    driver.get("https://www.rolex.com/");
	    driver.switchTo().window(parentWidow);
	    //-----------------------------------------------
	    // condition to break loop and to stop switching
	    Set<String> allwindows = driver.getWindowHandles();
	    for (String windowId :allwindows)
	    {
	        driver.switchTo().window(parentWidow);
	        Thread.sleep(2000);
	    	String actualUrl = driver.getCurrentUrl();
	    	// condition to break loop and to stop switching
	    if (expectedUrl.equals(actualUrl))
	    {
	    	break;
	    }
	    }
	  }
}
	    
	    
	
	
	  
