package org.automation.LocatingElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TolocateTheLogingButtonUsingCssSelector 
{
    public static void main(String[] args) 
    {
	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://demowebshop.tricentis.com/registerresult/1");
	    driver.findElement(By.linkText("Log in")).click();
	    driver.findElement(By.cssSelector("input[id='Email']")).sendKeys("bhosale3690@gmail.com");
	    driver.findElement(By.id("Password")).sendKeys("akshay@8226");
	    driver.findElement(By.cssSelector("input[value='Log in']")).click();
	}
}
