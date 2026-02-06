package org.automation.LocatingElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FecthingThePricesAllProduct
{
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.amazon.in/");
	Thread.sleep(4000);
	//driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("human brain");
	driver.findElement(By.id("nav-search-submit-button")).click();
	   List<WebElement> prices = driver.findElements(By.className("a-price-whole"));
	   for (WebElement priceElement : prices)
	   {
		   System.out.println(priceElement.getText());
	   }
	   
}
}
