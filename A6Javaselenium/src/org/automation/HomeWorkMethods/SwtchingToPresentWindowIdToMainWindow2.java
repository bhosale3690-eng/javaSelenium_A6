package org.automation.HomeWorkMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwtchingToPresentWindowIdToMainWindow2 
{
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.swiggy.com/");
     String mainwindowid = driver.getWindowHandle();
     driver.switchTo().newWindow(WindowType.TAB);
     driver.get("https://blinkit.com/");
     driver.switchTo().newWindow(WindowType.WINDOW);
     driver.switchTo().window(mainwindowid);
}
}
