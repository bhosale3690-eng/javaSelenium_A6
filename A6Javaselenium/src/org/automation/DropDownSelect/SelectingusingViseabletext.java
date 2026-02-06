package org.automation.DropDownSelect;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectingusingViseabletext 
{
 public static void main(String[] args) throws InterruptedException 
 {
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.facebook.com/reg/");
		     WebElement dateDropdown = driver.findElement(By.id("month"));
		     Select select = new Select(dateDropdown);
		     List<WebElement> alloptions = select.getOptions();
		     for( WebElement option :alloptions)
		     {
		    	 
		    Thread.sleep(250);
		    String text = option.getText();
		    select.selectByVisibleText(text);
		    System.out.println(text);

		    
   }
}
}
