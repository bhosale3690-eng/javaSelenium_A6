package org.automation.HomeWorkMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class UseingtheGetpositonandSetthePosition 
{
  public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.facebook.com/");
	   Point position = driver.manage().window().getPosition();
	   System.out.println(position);
	   
	   System.out.println("X cordinate: " +position.getX());
	   System.out.println("Y cordinate: "+ position.getY());
	   Point targetposition = new Point(0, 0);
	   Dimension d = new Dimension(500, 1000);
	   driver.manage().window().setSize(d);
	   driver.manage().window().setPosition(targetposition);
	   
	   driver.switchTo().newWindow(WindowType.WINDOW);
	   driver.get("https://www.facebook.com/");
	   Point targetposition2 = new Point(450, 0);
	   driver.manage().window().setPosition(targetposition2);
	   
	   driver.switchTo().newWindow(WindowType.WINDOW);
	   driver.get("https://www.facebook.com/");
	   Point targetposition3 = new Point(50, 0);
	   driver.manage().window().setPosition(targetposition3);

	   
	   
	   

	   
}
}
