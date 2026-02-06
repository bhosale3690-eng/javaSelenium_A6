package org.automation.PopupHandling;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingChildWindoPopup
{
  public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://retail.sbi.bank.in/retail/login.htm");
	// Fecthing the parent window id
	String parentWindowId = driver.getWindowHandle();
	driver.findElement(By.partialLinkText("CONTINUE TO LOGIN")).click();
	driver.findElement(By.partialLinkText("Forgot Username")).click();
	//fetch the all window Id
	  Set<String> allwindowId = driver.getWindowHandles();
	  //remove the parent the parent windowID
	  //so only child window id present
	  allwindowId.remove(parentWindowId);
	  for( String childwindowID :allwindowId)
	  {
		  driver.switchTo().window(childwindowID);
	  }
	  driver.findElement(By.id("nextstep")).click();
}
}
