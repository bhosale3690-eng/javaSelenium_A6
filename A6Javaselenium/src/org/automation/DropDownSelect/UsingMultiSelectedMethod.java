package org.automation.DropDownSelect;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UsingMultiSelectedMethod 
{
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("http://omayo.blogspot.com/");
	WebElement Multiselectdropdown = driver.findElement(By.id("multiselect1"));
	Select select = new Select(Multiselectdropdown);
	if(select.isMultiple())
		System.out.println("is multi selected");
	
	else
		System.out.println("is single selected");
	 List<WebElement> alloptions = select.getOptions();
	 for(WebElement option :alloptions)
	 {
		String text = option.getText();
		select.selectByVisibleText(text);
	 }
	 Thread.sleep(2000);
	 // deselcted an options on based on index
	 select.deselectByIndex(1);
	 Thread.sleep(2000);
	 // deselect an option by using visibale text
	 select.deselectByVisibleText("Audi");
	 Thread.sleep(2000);
	 // selectd an option using value
	 select.selectByIndex(0);
	 Thread.sleep(2000);
	 // deselcted by using value
	 select.deselectByValue("volvox");
	 Thread.sleep(2000);
	 // deselect using all the options
	 select.deselectAll();

	
	
}
}
