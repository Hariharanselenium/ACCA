package com.thinktimetechno.projects.website.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class TypeOfProfessionPage {

	public void verify_typeofprofessiontab() {
		WebElement typeofprofession = WebUI
				.waitForElementVisible(By.xpath(FrameworkConstants.PLEASE_CHOOSE_YOUR_PROFESSION));
		String typeofprofessiontext = typeofprofession.getText();

		Assert.assertEquals(typeofprofessiontext, FrameworkConstants.PLEASE_CHOOSE_YOUR_PROFESSION_TEXT);
	}

	public void select_profession(String profession) throws InterruptedException {
	    String locator = "(//a[contains(text(),'" + profession + "')])[1]";
	    By professionElement = By.xpath(locator);
	//	WebUI.clickElement(By.xpath("(//a[contains(text(),'" + profession + "')])[1]"));
	  //  By professionElement = By.xpath(locator);

	    try {
	        if (WebUI.verifyElementPresent(professionElement, 20)) { // waits up to 10 seconds
	            WebUI.clickElementWithJs(professionElement);
	            System.out.println("✅ Profession selected: " + profession);
	        } else {
	            Assert.fail("❌ Profession option not found on UI: " + profession);
	        }
	    } catch (Exception e) {
	        Assert.fail("❌ Failed to select profession: " + profession + ". Error: " + e.getMessage());
	        if (WebUI.verifyElementPresent(professionElement, 20)) { // waits up to 10 seconds
	            WebUI.clickElementWithJs(professionElement);
	    }
	}
	Thread.sleep(5000);    
	}
	
}


