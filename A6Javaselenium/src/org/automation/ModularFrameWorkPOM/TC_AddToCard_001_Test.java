package org.automation.ModularFrameWorkPOM;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC_AddToCard_001_Test extends BaseTest
{
   @Test
   public void AddToCardMethod() throws InterruptedException 
   {
	  BasePage bp =  new BasePage(driver);
	  bp.getElectrickLink().click();
	  
	   ElectronicsPage ep = new ElectronicsPage (driver);
	   ep.getCellPhoneLink().click();
	   
	     CellPhonesPage cpp = new CellPhonesPage(driver); 
	     cpp.getCellPhoneAddtoCardButton().click();
	     
	     SoftAssert Sa = new SoftAssert();
	      Sa.assertEquals(cpp.getAddToCardMassge().isDisplayed(), true,"product is not add to card");
	      Thread.sleep(3000);
	      Sa.assertAll();
	     
  }
}
