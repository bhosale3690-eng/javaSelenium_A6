package org.automation.HomeWorkMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1
{
 public static void main(String[] args)
 {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	//  1 :- browser lounching using getTitle();
	driver.get("https://www.flipkart.com/");
	
	// 2 :- Fecthing the title by using getTitle();
	String Title = driver.getTitle();
	System.out.println("Title of web page:-  "+Title);
	
	// 3:- Fetching the currentUrl of web page
	String cureentUrl = driver.getCurrentUrl();
	System.out.println("Current url of web page :- "  +cureentUrl);

	
	
	// 4:- Fetching the source code of application 
	String sourcecode = driver.getPageSource();
	System.out.println("Source code of web page :-"  +sourcecode);

	
	// 5:- using close();, close the web page
	driver.close();
	
	// 6:- using the quit(); method closed in all tab or windows on the desktop
	driver.quit();
}
}
