package org.automation.ModularFrameWorkPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage  extends BasePage
{
	    //Declaration
		@FindBy(id="Email") private WebElement loginEmailTextBox;
		@FindBy(id="Password") private WebElement LoginPasswordTextBox;
		@FindBy(id="RememberMe") private WebElement rememberMeCheckBox ;
		@FindBy(linkText = "Forgot password?") private WebElement forgotPasswordLink;
		@FindBy(xpath = "//input[@value='Log in']") private WebElement loginButton;
		
		//Initialization
		public LoginPage(WebDriver driver)
		{
			super(driver);
			PageFactory.initElements( driver,this);
		}
		
		
		//Utilization
		public WebElement getLoginEmailTextBox() {
			return loginEmailTextBox;
		}

		public WebElement getLoginPasswordTextBox() {
			return LoginPasswordTextBox;
		}

		public WebElement getRememberMeCheckBox() {
			return rememberMeCheckBox;
		}

		public WebElement getForgotPasswordLink() {
			return forgotPasswordLink;
		}

		public WebElement getLoginButton() {
			return loginButton;
		}		
		
}