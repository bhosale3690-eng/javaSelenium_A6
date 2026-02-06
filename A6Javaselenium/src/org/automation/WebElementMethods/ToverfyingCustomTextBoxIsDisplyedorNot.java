package org.automation.WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToverfyingCustomTextBoxIsDisplyedorNot 
{
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/reg");
	// locate the text box of custom radio button
	    WebElement customtexbox = driver.findElement(By.id("custom_gender"));
	    // NOT PORETAOR USE
	    if( !customtexbox.isDisplayed())
	    {
	    	driver.findElement(By.xpath("//label[text()='Custom']/input")).click();
	    	
	    }
	    customtexbox.sendKeys("LGBTQ+");
}
}
