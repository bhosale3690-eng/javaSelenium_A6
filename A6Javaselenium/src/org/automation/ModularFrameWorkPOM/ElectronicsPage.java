package org.automation.ModularFrameWorkPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ElectronicsPage 
{
  //Declartion
	@FindBy(partialLinkText = "Cell phones")private WebElement CellPhoneLink;
	@FindBy(partialLinkText = "Camera, photo")private WebElement  photoLink;
	
	public ElectronicsPage(WebDriver driver) {
		PageFactory.initElements( driver , this);
	}

	public WebElement getPhotoLink() {
		return photoLink;
	}

	public WebElement getCellPhoneLink() {
		// TODO Auto-generated method stub
		return CellPhoneLink;
	}
	

}