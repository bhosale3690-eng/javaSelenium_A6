package org.automation.HomeWorkMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwetchingToPresentWindowTOMainWindows 
{
	String expectedUrl = "https://www.tcs.com/";
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.microsoft.com/en-in");
	// captechring The windowId of main Window
	  String mainwindowid = driver.getWindowHandle();
	  // open new tab
	  driver.switchTo().newWindow(WindowType.TAB);
	  driver.get("https://student.qspiders.com/login");
	  // open new window
	  driver.switchTo().newWindow(WindowType.WINDOW);
	  driver.get("https://www.tcs.com/");
	  driver.switchTo().window(mainwindowid);
	  String qsidwindow = driver.getWindowHandle();
	  driver.switchTo().window(qsidwindow);
	      String tcswindowid = driver.getWindowHandle();
	  
}
}
