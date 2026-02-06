package org.automation.ModularFrameWorkPOM;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC_BuyProduct_003_Test extends BaseTest{

	@Test
	public void buyProductMethod() throws InterruptedException 
	{
		BasePage bp = new BasePage(driver);
		bp.getElectrickLink().click();
		
		ElectronicsPage ep = new ElectronicsPage(driver);
		ep.getCellPhoneLink().click();
		
		CellPhonesPage cpp = new CellPhonesPage(driver);
		cpp.getCellPhoneAddtoCardButton().click();
		
		 SoftAssert sa = new SoftAssert();
		 sa.assertEquals(cpp.getAddToCardMassge().isDisplayed(), true, "Product is not added to cart");
		 Thread.sleep(3000);
		 
		 bp.getShoppingCartLink().click();
		 
		 ShoppingCartPage scp=new ShoppingCartPage(driver);
		 scp.getSmartPhoneCartItem().click();
		 scp.getTermsandconditionscheckbox().click();
		 scp.getCheckOutButton();
	}
}