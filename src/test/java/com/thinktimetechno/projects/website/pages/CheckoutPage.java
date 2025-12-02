package com.thinktimetechno.projects.website.pages;

import org.openqa.selenium.By;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class CheckoutPage {
	
	
	  public void Proceed_to_Checkout_cardpage() {
	        WebUI.clickElement(By.xpath(FrameworkConstants.PROCEED_TO_CHECKOUT_CARDPAGE));
	    }
	    
	    public void Proceed_to_Checkout_cardpage2() {
	        WebUI.clickElement(By.xpath(FrameworkConstants.PROCEED_TO_CHECKOUT_CARDPAGE2));
	    }
	    
	    public void verify_checkoutPageDisplays() {
	        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.CHECKOUT_PAGE_TITLE));
	    }


}
