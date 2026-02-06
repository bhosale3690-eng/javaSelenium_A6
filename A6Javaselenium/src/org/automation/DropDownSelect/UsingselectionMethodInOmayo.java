package org.automation.DropDownSelect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UsingselectionMethodInOmayo
{
  public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://omayo.blogspot.com/");
	
	    WebElement dropdowanElement = driver.findElement(By.id("drop1"));
	    Select select = new Select(dropdowanElement);
	    // selecting an option an based on tag text or vesibale text
	    select.selectByVisibleText("doc 3");
	    Thread.sleep(2000);
	    // selecting an action based on value
	    select.selectByValue("def");
	    Thread.sleep(2000);
	    // selecting using index value
	    select.selectByIndex(3);
}
}
