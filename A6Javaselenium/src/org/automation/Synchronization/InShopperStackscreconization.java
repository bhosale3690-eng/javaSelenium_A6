package org.automation.Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InShopperStackscreconization
{
 public static void main(String[] args)
 {
     WebDriver driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
     WebDriverWait explicitWait =  new WebDriverWait(driver,Duration.ofSeconds(15));
       driver.get("https://shoppersstack.com/products_page/57");
       driver.findElement(By.xpath("//input[@id='Check Delivery']")).sendKeys("411003");
       WebElement checkbutton = driver.findElement(By.id("Check"));
       
       explicitWait.until(ExpectedConditions.elementToBeClickable(checkbutton));
       checkbutton.click();
       
       
       
       
       
}
}
