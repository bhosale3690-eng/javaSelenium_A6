package org.automation.WebElementMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class ValidatingTheEmailEnterInBlogin 
{
  public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	String email ="bhosale1234@gmail.com";
	  WebElement emailTextBox = driver.switchTo().activeElement();
	 // emailTextBox.clear();
	  emailTextBox.sendKeys("bhosake");
	  // Fetching class attribute value
	  System.out.println(emailTextBox.getAttribute("class"));
	  emailTextBox.sendKeys(email);
	 String enteredemailid =emailTextBox.getAttribute("value");
	 if(email.equals(enteredemailid))
		 System.out.println("valid email");
	 
	 else
	 {
		 System.out.println("not valid");
	 }
	  
	  
	  
}
}
