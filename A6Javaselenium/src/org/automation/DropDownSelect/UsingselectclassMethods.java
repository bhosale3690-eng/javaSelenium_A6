package org.automation.DropDownSelect;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UsingselectclassMethods
{
  public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://www.facebook.com/reg/");
    WebElement dateDropdown = driver.findElement(By.id("day"));
    Select select = new Select(dateDropdown);
    // verifing the date dropdown is single- selected or multi-selectd
    if(select.isMultiple());
    
    else
    	System.out.println("single - selected dropdown");
    
       // feacthing the all option of the drop down
    
        List<WebElement> alloptions = select.getOptions();
        
        // selecting all one by one using getallbyindex() in loop
        
        for(int index =0; index < alloptions.size();index++)
        	
        {
           Thread.sleep(250);
           select.selectByIndex(index);

        }
        
    
}
}
