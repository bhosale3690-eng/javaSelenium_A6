package org.automation.ModularFrameWorkPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage 
{
	@FindBy(xpath = "(//a[text()='Smartphone'])[2]/../..//input[@name='removefromcart']")private WebElement smartPhoneCartItem;
	@FindBy(name  = "updatecart")private WebElement updateCartButton;
	@FindBy(name  = "continueshopping")private WebElement continueShoppingButton;
	@FindBy(name  = "termsofservice")private WebElement termsandconditionscheckbox;
	@FindBy(name  = "checkout")private WebElement checkOutButton;
	
	public ShoppingCartPage(WebDriver driver) 
	{
		PageFactory.initElements(driver,this);
	}

	public WebElement getSmartPhoneCartItem() {
		return smartPhoneCartItem;
	}

	public WebElement getUpdateCartButton() {
		return updateCartButton;
	}

	public WebElement getContinueShoppingButton() {
		return continueShoppingButton;
	}

	public WebElement getTermsandconditionscheckbox() {
		return termsandconditionscheckbox;
	}

	public WebElement getCheckOutButton() {
		return checkOutButton;
	}
	
	//operational method / Business Logic
	public void removeSmartPhoneMethod() throws InterruptedException 
	{
		smartPhoneCartItem.click();
		Thread.sleep(500);
		updateCartButton.click(); 
	}

	


}