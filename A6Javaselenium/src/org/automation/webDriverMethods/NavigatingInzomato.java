package org.automation.webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigatingInzomato 
{
	public static void main(String[] args) 
	{
	   WebDriver driver = new ChromeDriver();
	   driver.get("https://www.zomato.com/");
	   System.out.println("zomato");
		
	}

	}
