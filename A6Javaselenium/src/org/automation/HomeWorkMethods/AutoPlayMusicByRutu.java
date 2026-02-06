package org.automation.HomeWorkMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoPlayMusicByRutu 
{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://open.spotify.com/");
		String PageTitle=driver.getTitle();
		System.out.println(PageTitle);
		System.out.println("Open Spotify Successfully");
		
        driver.findElement(By.id("onetrust-close-btn-container")).click();
        driver.findElement(By.xpath("//span[text()='Log in']")).click();
        System.out.println("Click on login button");
        
        driver.findElement(By.id("username")).sendKeys("rutujaj652@gmail.com");
        System.out.println("Keep username Successfully");
        
        driver.findElement(By.xpath("//span[text()='Continue']")).click();
        System.out.println("Click on Continue Button");
        
        driver.findElement(By.xpath("//button[text()='Log in with a password']")).click();
        System.out.println("Click on Log in with a password Button");
		
        driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Spotify@singup");
        System.out.println("Keep the password Successfully");
        
        driver.findElement(By.xpath("//span[text()='Log in']")).click();
        System.out.println("Click on login Button");
        Thread.sleep(5000);
        
        driver.findElement(By.xpath("//button[@aria-label=\"Play\"]")).click();
        System.out.println("Print");
        
		//driver.quit();
		
		
	}

}

