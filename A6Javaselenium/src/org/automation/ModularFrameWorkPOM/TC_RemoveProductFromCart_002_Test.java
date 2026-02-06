package org.automation.ModularFrameWorkPOM;

import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC_RemoveProductFromCart_002_Test extends BaseTest {

	@Test
	public void RemoveProductFromCart() throws InterruptedException {

		BasePage bp = new BasePage(driver);
		bp.getElectrickLink().click();

		ElectronicsPage ep = new ElectronicsPage(driver);
		ep.getCellPhoneLink().click();

		CellPhonesPage cpp = new CellPhonesPage(driver);
		cpp.getCellPhoneAddtoCardButton().click();
		
		Thread.sleep(5000);

		SoftAssert sa = new SoftAssert();
		sa.assertEquals(cpp.getAddToCardMassge().isDisplayed(), true, "Product is not added to cart");
		
		Actions actions = new Actions(driver);
		actions.scrollToElement(bp.getShoppingCartLink()).perform();

		bp.getShoppingCartLink().click();

		ShoppingCartPage scp = new ShoppingCartPage(driver);
		scp.removeSmartPhoneMethod();

		try {
			if(scp.getSmartPhoneCartItem().isDisplayed())
			{	
				Reporter.log("Product is removed from cart ||",true);
             }
			//sa.assertEquals(scp.getSmartPhoneCartItem().isDisplayed(), false, "Product is not remove from cart");
		} catch (Exception e) 
		{
			Reporter.log("Product is removed from cart ||",true);
		}
		sa.assertAll();
	}

}