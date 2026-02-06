package org.automation.HomeWorkMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoctingProductUsingxpathusingContainsInDemoShop 
{
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	driver.findElement(By.linkText("Log in")).click();
	driver.findElement(By.id("Email")).sendKeys("bhosale3690@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("akshay@8226");
	driver.findElement(By.className("login-button")).click();
	driver.findElement(By.className("ELECTRONICS")).click();
	driver.findElement(By.id("small-searchterms")).sendKeys("mobiles");
    driver.findElement(By.className("search-box-button")).click();
    
}
}
