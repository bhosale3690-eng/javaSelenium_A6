package org.automation.webDriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class fourbrowseropingsamedimenshion {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.royalenfield.com/in/en/motorcycles/");
		
		
		/* Point targetPosition = new Point(-8, -8);
		driver.manage().window().setPosition(targetPosition); */
 
		// For First window:
		driver.manage().window().setPosition(new Point(-8, -8));
		driver.manage().window().setSize(new Dimension(400, 1100));
        		
		
		// For Second window:
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.flipkart.com/");
		
		driver.manage().window().setPosition(new Point(500, -8));
		driver.manage().window().setSize(new Dimension(400, 1100));

		
		// For Third window:
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.bikewale.com/best-sports-bikes-in-india/");
		
		// For fourth window:
		driver.manage().window().setPosition(new Point(1000, -8));
		driver.manage().window().setSize(new Dimension(400, 1100));
		
		
	}
}