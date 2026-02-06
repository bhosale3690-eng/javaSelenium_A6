package org.automation.Synchronization;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


     public class PassingTheDataInorangeHRM
{
	
      public static void main(String[] args)
   
    {
    	
       WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
       driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
       WebElement usernametextBox = driver.findElement(By.name("username"));
       WebElement passwordTextBox = driver.findElement(By.name("password"));
   
       Actions actions = new Actions(driver);
       
       actions.moveToElement(usernametextBox).sendKeys(usernametextBox, "Admin")
       .moveToElement(passwordTextBox).click().sendKeys(passwordTextBox, "admin123")
       .keyDown(Keys.ENTER).perform();
       
    }
}
