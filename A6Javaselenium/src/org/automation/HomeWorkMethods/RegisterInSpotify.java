package org.automation.HomeWorkMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterInSpotify
{
public static void main(String[] args) throws InterruptedException
  {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://open.spotify.com/");
	driver.findElement(By.xpath("//button[text()='Sign up']")).click();
	driver.findElement(By.id("username")).sendKeys("akshaybhosale436@gmail.com");
	Thread.sleep(2000);

	driver.findElement(By.xpath("//span[text()='Next']")).click();
	driver.findElement(By.id("new-password")).sendKeys("akshay@1234");
	
	
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[@aria-label='Close']")).click();
	driver.findElement(By.xpath("//span[text()='Next']")).click();
	
	Thread.sleep(3000);
	driver.findElement(By.id("displayName")).sendKeys("akkii");
	driver.findElement(By.id("year")).sendKeys("2003");
	driver.findElement(By.xpath("//option[text()='February']")).click();
	driver.findElement(By.id("day")).sendKeys("20");
	driver.findElement(By.xpath("//span[text()='Man']/..//span[contains(@class,'Indicator') and //input[@value='male'] ]")).click();
	driver.findElement(By.xpath("//span[text()='Next']")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//span[contains(text(),'I would ')]/..//span[contains(@class,'Indicator')]")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//span[text()='Sign up']")).click();
	driver.findElement(By.xpath("//div[@role='presentation']/../..//div[contains(@class,\"rc-anchor-center-ite\")]")).click();
	driver.findElement(By.xpath("//span[text()='Continue']")).click();
  }
 }
