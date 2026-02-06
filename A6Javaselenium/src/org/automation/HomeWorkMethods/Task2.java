package org.automation.HomeWorkMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 
{
  public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	// 1:- find element using id loctors in feacebook login page
	driver.findElement(By.id("email"));
	
	// 2:- find element using name locators in feacebook login page
	driver.findElement(By.name("login")).click();
	
	// 3:- find element by using linktext locator in demo shopping
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.linkText("Register")).click();
	
	//4 :- find element using partiallinktext locator in suzukimotorcyle app
	driver.get("https://www.suzukimotorcycle.co.in/product-details");
	driver.findElement(By.partialLinkText("ACCESSORIES")).click();
	
	// 5 :- FIND ELEMENT USING CLASS NAME IN DEMO WEB SHOP
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.className("login-button")).click();
	
	// 6:- FIND ELEMENT USING CSSSECTORS IN DEMO WEB SHOP
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.cssSelector("//input[value='Log in']")).click();
	
	//

	
}
}
