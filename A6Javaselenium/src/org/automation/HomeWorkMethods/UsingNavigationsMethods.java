package org.automation.HomeWorkMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNavigationsMethods 
{
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	//navigating to flipkart
	driver.get("https://www.flipkart.com/");
	Thread.sleep(1000);
	// navoget to jwaw motors
	driver.get("https://www.jawayezdimotorcycles.com/");
	Thread.sleep(2000);
	// navigate to flipkart by using back()
	driver.navigate().back();
	Thread.sleep(1000);
	// navigate to jawa by using forward()
	driver.navigate().forward();
	Thread.sleep(1000);
	// refeshing webpage by using  refresh()
	driver.navigate().refresh();
	// navigating titan watch using tostring()
	driver.navigate().to("https://www.titan.co.in/");
	Thread.sleep(3000);
	// navigate in to bookmayshow using to string()
	driver.navigate().to("https://in.bookmyshow.com/");
}
}
