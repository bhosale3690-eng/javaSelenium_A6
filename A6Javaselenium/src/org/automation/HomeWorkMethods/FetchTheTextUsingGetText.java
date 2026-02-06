package org.automation.HomeWorkMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchTheTextUsingGetText
{
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.amazon.in/");
	driver.get("https://www.amazon.in/");

	driver.findElement(By.className("a-button-text")).click();
	WebElement serchid = driver.findElement(By.id("twotabsearchtextbox"));
	System.out.println(serchid.getTagName());
	serchid.sendKeys("titan Watch fo mens",Keys.ENTER);
	    WebElement text = driver.findElement(By.xpath

			("//span[text()='Titan Workwear Quartz Multifunction Black Dial Black Metal Strap Watch for Men - NT1805NM02']"));
	System.out.println(text.getText());
}
 
}
