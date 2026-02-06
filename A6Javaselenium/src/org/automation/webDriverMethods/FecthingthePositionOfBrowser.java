package org.automation.webDriverMethods;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FecthingthePositionOfBrowser
{
   public static void main(String[] args) throws InterruptedException
  {
	 WebDriver driver=new ChromeDriver();
	 driver.get("https://www.royalenfield.com/in/en/motorcycles/");
	 Point position = driver.manage().window().getPosition();
	 System.out.println(position);
	 System.out.println("X : " +position.getX());
	 System.out.println("Y : "+ position.getX());
	 Thread.sleep(3000);
	 
	 // new Position
	 Point targetPosition =new Point(-500, 100);
	 driver.manage().window().setPosition(targetPosition);
}
}
