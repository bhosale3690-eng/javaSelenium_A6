package org.automation.HomeWorkMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LocateTheDropDownElementMultiSelectedDropDown 
{
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("http://omayo.blogspot.com/");
	
	    WebElement dropdowan = driver.findElement(By.id("multiselect1"));
	    Select select = new Select(dropdowan);
	    
	    select.selectByValue("volvox");
	    select.selectByIndex(1);
	    select.selectByVisibleText("Hyundai");
	    select.selectByIndex(3);
	    
	    select.deselectAll();
	    
}
}
