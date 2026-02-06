package org.automation.WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FecthingNameProductInAmezon
{
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.amazon.in/");
	driver.findElement(By.xpath("//button[text() = 'Continue shopping']")).click();
	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("shoes for mens");
	driver.findElement(By.id("nav-search-submit-button")).click();
	    WebElement productElement = driver.findElement(By.xpath
	   ("//span[contains(text(),'Men THUNDER-07 Stylis')]"));
	    String productName = productElement.getText();
	    System.out.println(productElement);
 }
}
