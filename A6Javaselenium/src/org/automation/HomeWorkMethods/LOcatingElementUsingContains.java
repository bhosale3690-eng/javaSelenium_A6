package org.automation.HomeWorkMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LOcatingElementUsingContains 
{
 public static void main(String[] args) throws InterruptedException {
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://blinkit.com/");
Thread.sleep(1000);
driver.findElement(By.xpath("//button[text()='Detect my location']")).click();
Thread.sleep(1000);
//driver.findElement(By.xpath("//div[contains(@class,'SearchBar') and contains(@class,'AnimationWrapper')]")).sendKeys("peenut buttur");
driver.findElement(By.id("animationText-2 ")).sendKeys("kurkura");
Thread.sleep(1000);
driver.findElement(By.id("animationText-1")).click();

}
 
}
