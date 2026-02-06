package org.automation.WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToveriyAnElementIsSelectedOrNot
{
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		 WebElement penCheckBox = driver.findElement(By.xpath("//input[@value='Pen'and @name]"));
		  WebElement bookChekbox = driver.findElement(By.xpath("//input[@value='Book']"));
		  System.out.println(penCheckBox.isSelected()?"pen checkbox is selected":"pen chackeBox is not selected");
		  System.out.println(bookChekbox.isSelected()? "book checkebox is selected ":"book checkebox is not selected");
	}
	
}
