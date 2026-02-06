package org.automation.HomeWorkMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollingInNokariHomeWork
{
	 public static void main(String[] args) 
	 {
		  WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.naukri.com/");
			WebElement target = driver.findElement(By.xpath("(//span[text()='Priority applicant'])[2]"));
			Actions actions = new Actions(driver);
			actions.scrollToElement(target).scrollByAmount(0, 250).perform();
			target.click();
	}
	}


