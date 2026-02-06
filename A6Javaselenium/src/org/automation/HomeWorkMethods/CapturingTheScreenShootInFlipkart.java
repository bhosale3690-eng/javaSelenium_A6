package org.automation.HomeWorkMethods;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class CapturingTheScreenShootInFlipkart
{
 public static void main(String[] args) throws IOException
 
 {
	 
	 LocalDateTime ldt = LocalDateTime.now();
	  String timestamp = ldt.toString().replace(":", "-");
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com/");
	
	TakesScreenshot ts= (TakesScreenshot)driver;
	
	 File Screenshot =ts.getScreenshotAs(OutputType.FILE);
	 File dest =new File("./Errorshots/"+timestamp+"screnshot.png");
	 FileHandler.copy(Screenshot, dest);			 
}
}
