package org.automation.webDriverMethods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNvaigationmethod2 
{
	public static void main(String[] args) throws InterruptedException, MalformedURLException
	{
	WebDriver driver =new ChromeDriver();
	driver.navigate().to("https://www.royalenfield.com/in/en/home/");
	Thread.sleep(2000);
	URL url=new URL("https://www.bikewale.com/suzuki-bikes/hayabusa/");
	driver.navigate().to(url);
	}

}
