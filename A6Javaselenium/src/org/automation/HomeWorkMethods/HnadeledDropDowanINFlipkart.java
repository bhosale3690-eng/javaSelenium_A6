package org.automation.HomeWorkMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HnadeledDropDowanINFlipkart
{
 public static void main(String[] args) {
	 WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get("https://www.flipkart.com/ls-eoss-base-inline-at-store");
	  WebElement dropdowan = driver.findElement(By.xpath("//span[text()='TVs & Appliances']"));
	  Select select =  new Select(dropdowan);
	  select.selectByVisibleText("TVs & Appliances");
}
}
