package com.thinktimetechno.projects.website.pages;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class BillingPage {

	public void verify_billingPageDisplays() {
	    WebElement billing = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.BILLINGPAGE_BILLING_INFORMATION_LABEL));
	    Assert.assertEquals(billing.getText(), FrameworkConstants.BILLINGPAGE_INFORMATION_TEXT);
	}

	public void verify_cartPageDisplays() {
	    WebElement cart = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.BILLINGPAGE_CART_DETAILS_LABEL));
	    Assert.assertEquals(cart.getText(), FrameworkConstants.BILLINGPAGE_CARTDETAILS_TEXT);
	}

	public void billing_details(String firstname, String lastname, String address, String city, String state,
	                            String zipcode, String country) {
	    WebUI.getWebElement(By.xpath(FrameworkConstants.BILLINGPAGE_FIRSTNAME_INPUT)).clear();
	    WebUI.setText(By.xpath(FrameworkConstants.BILLINGPAGE_FIRSTNAME_INPUT), firstname);

	    WebUI.getWebElement(By.xpath(FrameworkConstants.BILLINGPAGE_LASTNAME_INPUT)).clear();
	    WebUI.setText(By.xpath(FrameworkConstants.BILLINGPAGE_LASTNAME_INPUT), lastname);

	    WebUI.setText(By.xpath(FrameworkConstants.BILLINGPAGE_ADDRESS_INPUT), address);
	    WebUI.setText(By.xpath(FrameworkConstants.BILLINGPAGE_CITY_INPUT), city);
	    WebUI.setText(By.xpath(FrameworkConstants.BILLINGPAGE_STATE_DROPDOWN), state);
	    WebUI.setText(By.xpath(FrameworkConstants.BILLINGPAGE_ZIPCODE_INPUT), zipcode);
	    WebUI.setText(By.xpath(FrameworkConstants.BILLINGPAGE_COUNTRY_DROPDOWN), country);
	}

	public void click_sameasbilling_button() {
	    WebUI.clickElementWithJs(By.xpath(FrameworkConstants.BILLINGPAGE_SAME_AS_BILLING_CHECKBOX));
	}

	public void click_submitbilling_button() {
	    WebUI.clickElementWithJs(By.xpath(FrameworkConstants.BILLINGPAGE_SUBMIT_BILLING_BUTTON));
	}

	public void verify_handsonkit_PageDisplays() throws InterruptedException {
		//Thread.sleep(50000);
	    WebElement billing = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.BILLINGPAGE_HANDSON_KIT_LABEL));
	    Assert.assertEquals(billing.getText(), FrameworkConstants.BILLINGPAGE_HANDSON_TRAINING_TEXT);
	}

	public void selecttime() {
	    WebUI.selectOptionByIndex(By.xpath(FrameworkConstants.BILLINGPAGE_HANDSON_TIME_DROPDOWN), 2);
	}
	public void user_selects_date() {
		// Locate and click the first available date
		WebElement firstAvailableDate = WebUI.getWebElement(By.xpath(FrameworkConstants.BILLINGPAGE_CALENDAR_FIRSTDATE));
		firstAvailableDate.click();
	}

	public void click_PurchaseHandsonTraining_button() throws InterruptedException {
		//Thread.sleep(50000);
	//	WebUI.switchToFrameByIndex();
	    WebUI.clickElementWithJs(By.xpath(FrameworkConstants.BILLINGPAGE_HANDSON_PURCHASE_BUTTON));
	}

	public void user_selects_date(String dateStr) {
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.ENGLISH);
	    LocalDate targetDate = LocalDate.parse(dateStr, formatter);

	    DayOfWeek dayOfWeek = targetDate.getDayOfWeek();
	    if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
	        System.out.println("Weekend selected, skipping: " + targetDate);
	        return;
	    }

	    String targetMonth = targetDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
	    int targetYear = targetDate.getYear();
	    String targetDay = String.valueOf(targetDate.getDayOfMonth());

	    while (true) {
	        String displayedMonth = WebUI.getWebElement(By.className(FrameworkConstants.BILLINGPAGE_CALENDAR_MONTH_LABEL)).getText();
	        int displayedYear = Integer.parseInt(WebUI.getWebElement(By.className(FrameworkConstants.BILLINGPAGE_CALENDAR_YEAR_LABEL)).getText());

	        if (displayedMonth.equalsIgnoreCase(targetMonth) && displayedYear == targetYear) {
	            break;
	        } else {
	            WebUI.getWebElement(By.xpath(FrameworkConstants.BILLINGPAGE_CALENDAR_NEXT_BUTTON)).click();
	        }
	    }

	    String dayXpath = "//td[not(contains(@class, 'ui-datepicker-unselectable')) and not(contains(@class, 'ui-datepicker-week-end'))]/a[text()='" + targetDay + "']";
	    WebElement activeDate = WebUI.getWebElement(By.xpath(dayXpath));
	    activeDate.click();
	}

	public void selectcardtype(String card) {
	    // To implement when card type locator is added to properties
	}

	public void verify_hands_onkit_PageDisplays() throws InterruptedException {
		// TODO Auto-generated method stub
		 WebElement billing = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.BILLINGPAGE_HANDSON_KIT_LABEL01));
		    Assert.assertEquals(billing.getText(), FrameworkConstants.BILLINGPAGE_HANDSON_TRAINING_TEXT01);
//Thread.sleep(50000);
	}

}
