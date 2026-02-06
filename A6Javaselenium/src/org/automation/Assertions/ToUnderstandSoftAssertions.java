package org.automation.Assertions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ToUnderstandSoftAssertions 
{
   @Test
   public void LoginMethonds() throws InterruptedException 
   {
	   WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		
		//String expectedWellcomePagetitle ="Demo Web Shop";
		String expectedloginPagetitle ="demo web shop. Log in ";
		
		
		SoftAssert as = new SoftAssert();
		//as.assertEquals(driver.getTitle(), expectedWellcomePagetitle,"weelcome page is not displyed");
		
		
		driver.findElement(By.partialLinkText("Log in")).click();
		Thread.sleep(500);
		as.assertNotEquals(driver.getTitle(), expectedloginPagetitle,"Login page is not displyed");
		
		driver.findElement(By.name("Email")).sendKeys("amitraj12@gmail.com");
		Thread.sleep(500);
		driver.findElement(By.name("Password")).sendKeys("amitraj@1234");
		Thread.sleep(500);
		driver.findElement(By.xpath("//input[@value=\"Log in\"]")).click();
		Thread.sleep(100);
		//driver.quit();
		as.assertAll();

	}
	}


