package org.automation.ModularFrameWorkPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CellPhonesPage
// declration
{
   @FindBy(xpath = "//a[text()='Smartphone']/../../..//input[@value='Add to cart']")private WebElement CellPhoneAddtoCardButton;
   @FindBy(xpath = "//p[text()='The product has been added to your ']")private WebElement AddToCardMassge;
   
   //INTILAZATION
   public CellPhonesPage(WebDriver driver) 
   {
	   PageFactory.initElements( driver,this);
   }
   //utilization

   public WebElement getCellPhoneAddtoCardButton() {
	return CellPhoneAddtoCardButton;
   }

   public WebElement getAddToCardMassge() {
	return AddToCardMassge;
   }
   

}