package com.thinktimetechno.projects.website.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import com.thinktimetechno.keywords.WebUI;
import com.thinktimetechno.constants.FrameworkConstants;

public class PaymentPage {

    public void verify_paymentPageDisplays() {
    	
        WebElement payment = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.PAYMENTPAGE_HEADER));
        String paymenttext = payment.getText();
        Assert.assertEquals(paymenttext, FrameworkConstants.PAYMENTPAGE_HEADERTEXT);
    }

    public void verify_checkoutPageDisplays() {
        WebElement checkout = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.CHECKOUTPAGE_HEADER));
        String checkouttext = checkout.getText();
        Assert.assertEquals(checkouttext, FrameworkConstants.CHECKOUTPAGE_HEADERTEXT);
    }

    public void select_download_card() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.DOWNLOADCARD_BUTTON));
    }

    public void select_next() {
    	WebUI.scrollToElementToTop(By.xpath(FrameworkConstants.NEXT_LINK));
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.NEXT_LINK));
       
    }

    public void payment_details(String cardnumber, String expirationmonth,String expirationyear,String cvv,String cardname) throws InterruptedException {
       // WebUI.switchToFrameByIndex(1);
    //    WebUI.setText(By.xpath(FrameworkConstants.NAMEONCARD_INPUT), fullname);
        
    	WebUI.clickElementWithJs(By.id(FrameworkConstants.CREDITCARDNUMBER_INPUT));
        WebUI.setText(By.id(FrameworkConstants.CREDITCARDNUMBER_INPUT), cardnumber); 

        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.EXPIRATIONMONTH_INPUT));
       
        WebUI.selectOptionByText(By.xpath(FrameworkConstants.EXPIRATIONMONTH_INPUT), expirationmonth);
        
        // ✅ Select Expiration Year
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.EXPIRATIONYEAR_INPUT));
        WebUI.selectOptionByText(By.xpath(FrameworkConstants.EXPIRATIONYEAR_INPUT), expirationyear);
        
        WebUI.setText(By.xpath(FrameworkConstants.CVV_INPUT), cvv);
        WebUI.setText(By.xpath(FrameworkConstants.PAYMENT_CARD_NAME), cardname);
      
    }
    
	public void enter_payment_detail(String cardNumber, String expirationMonth, String ExpirationYear,String CVVCode,
	String FullNameonCard, String BillingAddress, String BillingCity, String BillingState, String BillingZip) throws InterruptedException {

			WebUI.setText(By.xpath(FrameworkConstants.CARD_NUMBER), cardNumber);
			Thread.sleep(3000);
			WebUI.setText(By.xpath(FrameworkConstants.PAYMENT_EXPIRATION_MONTH_DROPDOWN), expirationMonth);
			WebUI.setText(By.xpath(FrameworkConstants.PAYMENT_EXPIRATION_YEAR_DROPDOWN), ExpirationYear);
			WebUI.setText(By.xpath(FrameworkConstants.PAYMENT_CVV), CVVCode);
			
			// Fill in Full Name on Card
			WebUI.setText(By.xpath(FrameworkConstants.PAYMENT_CARD_NAME_FIELD), FullNameonCard);


			// Fill in Billing Address
			WebUI.setText(By.xpath(FrameworkConstants.PAYMENT_BILLING_ADDRESS_FIELD), BillingAddress);
			
			WebUI.setText(By.xpath(FrameworkConstants.PAYMENT_BILLING_CITY_FIELD), BillingCity);


			// Select Billing State
			 WebUI.waitForElementVisible(By.xpath(FrameworkConstants.PAYMENT_BILLING_STATE_DROPDOWN));
			  WebUI.selectOptionByText(By.xpath(FrameworkConstants.PAYMENT_BILLING_STATE_DROPDOWN), BillingState);


			// Set Billing Zip
			 WebUI.setText(By.xpath(FrameworkConstants.PAYMENT_BILLING_ZIP_FIELD), BillingZip);


			}
	
	public void click_save() throws InterruptedException {
		Thread.sleep(5000);
		WebUI.clickElementWithJs(By.xpath(FrameworkConstants.SAVE_BUTTON_XPATH));
		   Thread.sleep(10000);
		
	}
    

    public void card_details(String cardnumber, String expirationdate, String cvv) {
        WebUI.switchToFrameByElement(By.xpath(FrameworkConstants.IFRAME_SECUREPAYMENT));
        WebUI.waitForPageLoaded();
        WebUI.clickElement(By.xpath(FrameworkConstants.CARDNUMBER_INPUT));
        WebUI.setText(By.xpath(FrameworkConstants.CARDNUMBER_INPUT), cardnumber);
        WebUI.setText(By.xpath(FrameworkConstants.EXPIRYDATE_INPUT), expirationdate);
        WebUI.setText(By.xpath(FrameworkConstants.CVC_INPUT), cvv);
    }

    public void country_details(String countryName) {
        WebElement countryDropdown = WebUI.getWebElement(By.xpath(FrameworkConstants.COUNTRY_DROPDOWN));
        Select selectCountry = new Select(countryDropdown);
        selectCountry.selectByVisibleText(countryName);
    }

    public void verify_couponappliedDisplays(String msg) {
        WebElement successCoupon = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.COUPON_SUCCESS));
        String successCouponText = successCoupon.getText();
        Assert.assertEquals(successCouponText, msg);
    }

    public void verify_invalidcouponDisplays(String msg) {
        WebElement invalidCoupon = WebUI.waitForElementVisible(By.id(FrameworkConstants.COUPON_INVALID));
        String invalidCouponText = invalidCoupon.getText();
        Assert.assertEquals(invalidCouponText, msg);
    }

    public void verify_thankyouDisplays() {
        WebElement thankYou = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.THANKYOU_HEADER));
        String thankYouText = thankYou.getText();
        Assert.assertEquals(thankYouText, FrameworkConstants.THANKYOU_HEADERTEXT);
    }

    public void couponcode(String coupon) {
        WebUI.setText(By.xpath(FrameworkConstants.COUPON_INPUT), coupon);
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COUPON_APPLYBUTTON));
    }

    public void invalidcouponcode(String coupon) {
        WebUI.setText(By.xpath(FrameworkConstants.INVALIDCOUPON_INPUT), coupon);
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.INVALIDCOUPON_INPUT));
    }

    public void click_next_button() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.PAYMENT_CONTINUE_BUTTON));
   //     WebUI.clickElementWithJs(By.id(FrameworkConstants.NEXT_BUTTON));
        
    }
}
