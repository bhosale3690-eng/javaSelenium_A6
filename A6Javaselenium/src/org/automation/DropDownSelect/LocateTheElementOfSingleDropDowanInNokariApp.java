package org.automation.DropDownSelect;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LocateTheElementOfSingleDropDowanInNokariApp
{
	public static void main(String[] args) 
	{
		
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.naukri.com/");
          WebElement dropdowan = driver.findElement(By.id("id=\"expereinceDD\""));
           Select select = new Select(dropdowan);
           
	}
  
}
