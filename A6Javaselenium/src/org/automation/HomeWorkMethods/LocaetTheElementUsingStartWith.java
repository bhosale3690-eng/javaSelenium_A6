package org.automation.HomeWorkMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocaetTheElementUsingStartWith
{
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.royalenfield.com/");
driver.findElement(By.xpath("//button[text()='Accept']")).click();
	driver.findElement(By.xpath("//span[text()='Motorcycles']")).click();
}
}
