package org.automation.HomeWorkMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locatingloginButtonusingNameLocator
{
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	driver.findElement(By.name("email")).sendKeys("bhosale3690@gmail.com");
	driver.findElement(By.id("passContainer")).sendKeys("akshay@1234");
	driver.findElement(By.name("login")).click();
			
}
}
