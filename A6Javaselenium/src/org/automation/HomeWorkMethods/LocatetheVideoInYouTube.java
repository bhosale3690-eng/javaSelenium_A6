package org.automation.HomeWorkMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatetheVideoInYouTube 
{
 public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.youtube.com/");
	Thread.sleep(2000);
	driver.findElement(By.name("search_query")).sendKeys("pal pal jina");
	Thread.sleep(3000);
	driver.findElement(By.xpath("//button[@title= 'Search']")).click();
	driver.findElement(By.className("ytThumbnailViewModelImage")).click();

}
}

