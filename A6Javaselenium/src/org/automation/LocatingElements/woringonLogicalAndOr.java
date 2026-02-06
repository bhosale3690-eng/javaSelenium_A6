package org.automation.LocatingElements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class woringonLogicalAndOr {
    public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("file:///C:/Users/HP/Downloads/XpathLogicalAnd%20(1).html");
	// locatingf element using xpath by logical or
	driver.findElement(By.xpath(null));
	}
}
