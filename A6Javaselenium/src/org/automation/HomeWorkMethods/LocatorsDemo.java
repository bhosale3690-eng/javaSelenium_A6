package org.automation.HomeWorkMethods;


	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class LocatorsDemo {

		public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	    driver.get("https://www.saucedemo.com/");
//		driver.findElement(By.id("user-name")).sendKeys("standard_user");
//		System.out.println("Go with Username");
	//	
//		driver.findElement(By.name("password")).sendKeys("secret_sauce");
//		System.out.println("Passward is Print");
	//	
//		driver.findElement(By.className("submit-button")).click();
//		System.out.println("Long Butten Click Successfully");
		
		
		driver.findElement(By.cssSelector("input[id='user-name']")).sendKeys("standard_user");
		System.out.println("Go with Username");
		
		driver.findElement(By.cssSelector("input[id='password']")).sendKeys("secret_sauce");
		System.out.println("Passward is Print");
		
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		System.out.println("Click on Loin Butten");
		
		driver.manage().window().minimize();
		
		driver.close();
		
		
		


		}
}


