package org.automation.webDriverMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchingToParentTab
{
  public static void main(String[] args) 
  {
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://www.flipkart.com/watches/pr?sid=r18");
    String parentWidow = driver.getWindowHandle();
    System.out.println(parentWidow);
    driver.switchTo().newWindow(WindowType.TAB);
    driver.switchTo().newWindow(WindowType.WINDOW);
    driver.get("https://www.rolex.com/");
    driver.switchTo().window(parentWidow);
}
}
