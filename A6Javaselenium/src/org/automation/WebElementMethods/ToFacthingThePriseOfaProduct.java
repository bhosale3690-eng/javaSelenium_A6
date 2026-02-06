package org.automation.WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToFacthingThePriseOfaProduct 
{
   public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.amazon.in/");
	driver.get("https://www.amazon.in/");
	//Thread.sleep(1000);
	driver.findElement(By.className("a-button-text")).click();
	WebElement serchBox = driver.findElement(By.id("twotabsearchtextbox"));
	System.out.println(serchBox.getTagName());
    serchBox.sendKeys("i phone 16 plus",Keys.ENTER);
   WebElement price = driver.findElement(By.xpath("//span[text()='Apple iPhone 15 (128 GB) - Black']"));
    System.out.println(price.getText());
}
}
