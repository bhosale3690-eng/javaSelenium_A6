package org.automation.webDriverMethods;

import org.openqa.selenium.chrome.ChromeDriver;

public class FetchSourcecodeofAPage {
	public static void main(String[] args) 
	{
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://shoppersstack.com/");
		String sourceCode =driver.getPageSource();
		System.out.println(sourceCode);
		
	}

}
