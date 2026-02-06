package org.automation.TestNGFrameWork;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(org.automation.TestNGFrameWork.MyListeners.class)
public class TC_001_AddToCartTest extends BaseTest
{
	@Test
  public void AddtoCard() throws InterruptedException 
  {
		driver.findElement(By.partialLinkText("ELECTRONICS")).click();
		driver.findElement(By.partialLinkText("Cell phones")).click();
		 driver.findElement(By.xpath("//a[text()='Smartphone']/../..//input[@value='Add to cart']")).click();
		 WebElement massge = driver.findElement(By.xpath("//p[text()='The product has been added to your ']"));
	    // driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
	     if(massge.isDisplayed()) 
	     {
	    	 Reporter.log("product is addedd ", true);
	     }
	     else 
	     {
	    	 Reporter.log("product is not addedd",true);
	     }
  }
}
