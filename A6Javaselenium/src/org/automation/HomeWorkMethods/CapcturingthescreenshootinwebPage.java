package org.automation.HomeWorkMethods;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class CapcturingthescreenshootinwebPage
{
	 static LocalDateTime ldt = LocalDateTime.now();
	  static String timestamp = ldt.toString().replace(":", "-");
	
public static void main(String[] args) throws IOException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.google.com/");
	TakesScreenshot ts = (TakesScreenshot)driver;
	    File screeshot = ts.getScreenshotAs(OutputType.FILE);
	  File dest = new File("C:\\Users\\HP\\Desktop\\"+timestamp +"screeshot.png");
	  FileHandler.copy(screeshot, dest);
}
}
