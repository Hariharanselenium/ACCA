package com.thinktimetechno.projects.website.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class ShippingPage {

	
	
	public void enter_shipping_detail(String firstname, String lastname, String Company, String Address,
			 String city, String State, String Zip) throws InterruptedException {

		WebUI.setText(By.xpath(FrameworkConstants.SHIPPING_FIRST_NAME_FIELD), firstname);
		WebUI.setText(By.xpath(FrameworkConstants.SHIPPING_LAST_NAME_FIELD), lastname);
       WebUI.setText(By.xpath(FrameworkConstants.SHIPPING_COMPANY_FIELD), Company);	
       WebUI.setText(By.xpath(FrameworkConstants.SHIPPING_ADDRESS_FIELD), Address);
       WebElement address = WebUI.getWebElement(By.xpath(FrameworkConstants.SHIPPING_ADDRESS_FIELD));
       Thread.sleep(2000);
		address.sendKeys(Keys.ARROW_DOWN);
		address.sendKeys(Keys.ENTER);

		WebUI.clickElementWithJs(By.xpath(FrameworkConstants.SHIPPING_ADDRESS_PLUSBTN));

		WebUI.setText(By.xpath(FrameworkConstants.SHIPPING_CITY_FIELD), city);
		WebElement dropdown1 = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.SHIPPING_STATE_DROPDOWN));
	         Select select1 = new Select(dropdown1);
	         select1.selectByVisibleText(State); 
              WebUI.setText(By.xpath(FrameworkConstants.SHIPPING_ZIP_FIELD), Zip);
}
	
	public void click_the_save() throws InterruptedException {
		Thread.sleep(5000);
		WebUI.clickElementWithJs(By.xpath(FrameworkConstants.THE_SAVE_BUTTON_XPATH));
		Thread.sleep(5000);
	}
	
	public void click_submitorder() {
		WebUI.clickElementWithJs(By.xpath(FrameworkConstants.SUBMIT_ORDER_XPATH));
		
	}
	
}
