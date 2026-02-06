package org.automation.webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class UnderstandcloseandQUIT 
{
	public static void main(String[] args) throws InterruptedException 
	
	  {
		
	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.bikewale.com/");
	    driver.switchTo().newWindow(WindowType.TAB);
	    driver.get("https://auto.mahindra.com/");
	    driver.switchTo().newWindow(WindowType.WINDOW);
	    driver.get("https://www.rolex.com/");
	    driver.switchTo().newWindow(WindowType.WINDOW);
	    driver.get("https://www.flipkart.com/");
	    Thread.sleep(3000);
	    driver.close();
	    Thread.sleep(3000);
	    driver.quit();
  }
	
}
