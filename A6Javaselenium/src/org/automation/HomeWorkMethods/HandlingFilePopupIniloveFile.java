package org.automation.HomeWorkMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFilePopupIniloveFile
{
 public static void main(String[] args) {
	 WebDriver driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	 driver.get("https://www.ilovepdf.com/pdf_to_word");
	 driver.findElement(By.xpath("//input[@type='file']")) .sendKeys
	 ("C:\\Users\\HP\\Documents\\Akshay Bhosale.resume.pdf");
	 driver.findElement(By.id("processTaskTextBtn")).click();
	 driver.findElement(By.xpath("(//a[text()='Login'])[1]")).click();
}
}
