// 17/11/2025

package org.automation.LocatingElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TolocateTheLoginButtonUsingClassName {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/register");
		
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("bhosale3690@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("akshay@8226");
		driver.findElement(By.className("login-button")).click();
	}
}