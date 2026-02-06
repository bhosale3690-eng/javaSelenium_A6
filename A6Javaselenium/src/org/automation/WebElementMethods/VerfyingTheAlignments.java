package org.automation.WebElementMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerfyingTheAlignments
{
 public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	WebElement emailTextBox = driver.findElement(By.id("email"));
    WebElement passwordTextBox = driver.findElement(By.id("passContainer"));
	 
	 // feacthing size and location of both element
	  Dimension emailTBSize = emailTextBox.getSize();
	  Dimension passwordTBsize = passwordTextBox.getSize();
	  Point emailTextLoc = emailTextBox.getLocation();
	  Point passwordTextBoxLOC = passwordTextBox.getLocation();
	  
	  // verify the left alignments
	  if (emailTextLoc.getX()==emailTextLoc.getX())
		  System.out.println("left alignment is proper");
	  else
		  System.out.println("left alignment is notproper");
	  // Verifying the right alignment
	  if (emailTextLoc.getX()+emailTBSize.getWidth()==passwordTextBoxLOC.getY()-passwordTBsize.getHeight())
		  System.out.println("rigth alignemnt is proper");
	  else
		  System.out.println("right alinment is not proper");
	  // Versing overlapping issue 
	  if (passwordTextBoxLOC.getY()- (emailTextLoc.getY()+emailTBSize.getHeight())>0)
		  System.out.println("elemnents are not overlaping");
	  else
		  System.out.println("elemnts are overlappining");	  
}
}
