package org.automation.HomeWorkMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingAllAddToCardButtonInAmezon
{
  public static void main(String[] args) throws InterruptedException 
 {
  WebDriver driver = new ChromeDriver();
  driver.manage().window().maximize();
  driver.get("https://www.amazon.in/");
  Thread.sleep(3000);
  driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();

  driver.findElement(By.id("twotabsearchtextbox")).sendKeys("titan watch for mean");
  driver.findElement(By.id("nav-search-submit-button")).click();
  driver.findElement(By.xpath("//span[contains(text(),' Wrist Watch for Men -W153')]")).click();
}
}
