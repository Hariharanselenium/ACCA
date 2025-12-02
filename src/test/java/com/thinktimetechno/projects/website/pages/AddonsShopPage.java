package com.thinktimetechno.projects.website.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class AddonsShopPage {

	   public void verify_Storepage() {
	        WebElement courseselection = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.STORE_PAGE_SECTION));
	        Assert.assertEquals(courseselection.getText(), FrameworkConstants.STORE_PAGE_SECTION_TEXT);
	    }
	   
	   public void addmanual(String manual) {
			List<WebElement> productNames = WebUI.getWebElements(By.xpath(FrameworkConstants.ADD_MANUAL));

			// Get list of all "Add to Cart" buttons
			List<WebElement> addToCartButtons = WebUI.getWebElements(By.xpath(FrameworkConstants.ADD_MANUAL_BUTTON));

			// Loop through the product names to find the desired product
			for (int i = 0; i < productNames.size(); i++) {
			    String name = productNames.get(i).getText().trim();
			    
			    if (name.equalsIgnoreCase(manual)) {
			        // Click the corresponding cart button
			        addToCartButtons.get(i).click();
			        break;
			    }
			}
	   
}
}
