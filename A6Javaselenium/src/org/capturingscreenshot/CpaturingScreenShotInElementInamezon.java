package org.capturingscreenshot;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CpaturingScreenShotInElementInamezon
{
 public static void main(String[] args) {
WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://www.amazon.in/");
//Click only if present
By Button = By.xpath("//button[text() = 'Continue shopping']");
if (driver.findElements(Button).size() > 0) {
    driver.findElement(Button).click();
    
    
}

}
}
