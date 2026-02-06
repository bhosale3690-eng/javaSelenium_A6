package org.automation.HomeWorkMethods;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FatchingThePositionOfBrowser
{
  public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	   Point position = driver.manage().window().getPosition();
	   System.out.println(position);
	   System.out.println("X"+ position.getX());
	   System.out.println("Y"+ position.getY());
	   
	   // new position
      Point targetPosition = new Point(300, 200);
      System.out.println("X"+targetPosition.getX());
      System.out.println("Y"+targetPosition.getY());
	   
}
}
