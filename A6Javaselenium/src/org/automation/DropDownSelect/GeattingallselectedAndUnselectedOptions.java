package org.automation.DropDownSelect;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GeattingallselectedAndUnselectedOptions
{
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("file:///C:/Users/HP/Downloads/Bikes.html");
   WebElement MultiselectedDropDown = driver.findElement(By.id("Bikes"));
   Select select = new Select(MultiselectedDropDown);
   select.selectByIndex(4);
   select.selectByValue("hxp");
   select.selectByVisibleText("Jawa 42 Bobber");
   // logics to fetch all options
      List<WebElement> alloptions = select.getOptions();
      System.out.println("==========options=========");
      for(WebElement option:alloptions)
      {
    	  System.out.println(option.getText());
      }
        // logic to fetch the selected options
         List<WebElement> selectedoptions = select.getAllSelectedOptions();
         System.out.println();
         System.out.println("===========SELECTED OPTIONS==========");
         for(WebElement option:selectedoptions)
         {
        	 System.out.println(option.getText());
         }
         // logic to fetch the unselected options
         alloptions.removeAll(selectedoptions);
         System.out.println();
         System.out.println("==========UNSELECTED OPTIONS==========");
         for(WebElement option :alloptions)
         {
        	 System.out.println(option.getText());
         }
         System.out.println();
         // featching the fist selected options 
         System.out.println("Fistselected option:");
         System.out.println(select.getFirstSelectedOption().getText());
      
}
}
