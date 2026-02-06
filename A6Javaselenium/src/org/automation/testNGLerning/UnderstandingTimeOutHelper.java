package org.automation.testNGLerning;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class UnderstandingTimeOutHelper
{
   @Test(timeOut = 3000)
   public void UsingtimeoutTC() 
   {
	   WebDriver driver = new ChromeDriver();
	   driver.manage().window().maximize();
	   driver.get("https://www.triumphmotorcyclesindia.com/");
   }
}
