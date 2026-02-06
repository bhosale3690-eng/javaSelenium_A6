package org.automation.Frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UnderstadingNestedFramesHandel 
{
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://demoqa.com/nestedframes");
	
	//swtching to main frames to parent frame
	driver.switchTo().frame("frame1");
	   String text1 = driver.findElement(By.tagName("Body")).getText();
	   System.out.println(text1);
	   //swcthing to child frames
	   driver.switchTo().frame(0);
	   String text2 = driver.findElement(By.tagName("p")).getText();
	   System.out.println(text2);
	   // switching to back parent frames
	   driver.switchTo().parentFrame();
	   
	   
	
}
}
