package org.automation.HomeWorkMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoPlayMusiceInSpoftyfy
{
	public static void main(String[] args) throws InterruptedException
	  {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://open.spotify.com/");
		driver.findElement(By.id("onetrust-close-btn-container")).click();
		driver.findElement(By.xpath("//span[text()='Log in']")).click();
		driver.findElement(By.id("username")).sendKeys("akshaybhosale436@gmail.com");
		driver.findElement(By.xpath("//span[text()='Continue']")).click();
		
		
		driver.findElement(By.xpath("//button[text()='Log in with a password']")).click();
		driver.findElement(By.id("password")).sendKeys("akshay@1234");
		driver.findElement(By.xpath("//span[text()='Log in']")).click();
		
		driver.findElement(By.xpath("//button[@aria-label=\"Play\"]")).click();
		
		
		//driver.findElement(By.xpath("//input[@placeholder='What do you want to play?']")).sendKeys("shree swami samarth", Keys.ENTER);
		//driver.findElement(By.xpath("//button[text()='Dismiss']")).click();
		//driver.findElement(By.xpath("//div[text()='Shree Swami Samarth']")).click();
		//driver.findElement(By.xpath("//div[text()='स्वामी समर्थ तारक मंत्र - निशंक होई रे मना']")).click();
}
}