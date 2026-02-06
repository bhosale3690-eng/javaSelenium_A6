package org.automation.ModularFrameWorkPOM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToUnderstandStaleElementExcepationInPOM
{
  public static void main(String[] args) throws InterruptedException
   {
	  WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		WebElement loginlink = driver.findElement(By.partialLinkText("Log in"));
		loginlink.click();
		
		WebElement emailText = driver.findElement(By.name("Email"));
		emailText.sendKeys("amitraj12@gmail.com");
		Thread.sleep(500);
		
		
		WebElement passwordtext = driver.findElement(By.name("Password"));
		//by mee indriduce problem to undersand the excepation
		driver.navigate().refresh();
		passwordtext.sendKeys("amitraj@1234");
		Thread.sleep(500);
		
		WebElement loginbutton = driver.findElement(By.xpath("//input[@value=\"Log in\"]"));
		loginbutton.click();
		Thread.sleep(100);
}
}
