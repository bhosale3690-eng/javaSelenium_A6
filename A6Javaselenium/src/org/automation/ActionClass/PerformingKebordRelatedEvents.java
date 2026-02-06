package org.automation.ActionClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class PerformingKebordRelatedEvents
{
    public static void main(String[] args) throws InterruptedException
 {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	 
	 WebElement usernametextbox = driver.findElement(By.name("username"));
	 WebElement passwordtextbox = driver.findElement(By.name("password"));
	 
	 Actions actions = new Actions(driver);
	
	//actions.sendKeys(usernametextbox, "Admin")
	//.sendKeys(passwordtextbox, "admin123",Keys.ENTER).perform();
	
	 actions.moveToElement(usernametextbox).sendKeys(usernametextbox, "Admin")
	.moveToElement(passwordtextbox).click().sendKeys(passwordtextbox, "admin123")
	.keyDown(Keys.ENTER).perform();
}
}
