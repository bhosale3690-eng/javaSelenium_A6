package org.automation.ModularFrameWorkPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BasePage
//DECLECRITAION
{
 @FindBy(linkText = "Register") private WebElement RegisterLink;
 @FindBy(linkText = "Log in") private WebElement Loginlink;
 @FindBy(xpath =  "//span[text()='Shopping cart']") private WebElement shoppingCartLink;
 @FindBy(xpath = "//span[text()='Wishlist']") private WebElement WishListLink;
 @FindBy(partialLinkText = "Books")private WebElement Booklink;
 @FindBy(partialLinkText = "Computers")private WebElement Coumpters;
 @FindBy(partialLinkText = "Electronics")private WebElement ElectrickLink; 
 @FindBy(xpath = "//a[text()='Log out']")private WebElement LogoutLink;

 WebDriver driver;
//INTTILAZATION
public BasePage(WebDriver driver) 
//to save the addres of cureent object 
{
	this.driver = driver;
	PageFactory.initElements(driver,this);
}
// utilization

public WebElement getRegisterLink() {
	return RegisterLink;
}

public WebElement getLoginlink() {
	return Loginlink;
}

public WebElement getShoppingCartLink() {
	return shoppingCartLink;
}

public WebElement getWishListLink() {
	return WishListLink;
}

public WebElement getBooklink() {
	return Booklink;
}

public WebElement getCoumpters() {
	return Coumpters;
}

public WebElement getElectrickLink() {
	return ElectrickLink;
}
public WebElement getLogoutLink() {
	return LogoutLink;
}




}
