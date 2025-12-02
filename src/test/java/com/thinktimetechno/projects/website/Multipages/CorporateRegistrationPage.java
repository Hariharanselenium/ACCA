package com.thinktimetechno.projects.website.Multipages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.driver.DriverManager;
import com.thinktimetechno.keywords.WebUI;

public class CorporateRegistrationPage {

    public void cpr_enter_registration_details(String firstName, String lastname, String companyname, String phonenumber,
            String emailaddress, String createpassword, String confirmpassword) {
        String dateTime = new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date());
        String emailAddress = emailaddress.replace("john.doe", "john.doe" + dateTime);

        String Companyname = companyname.replace("Thinktime", "Thinktime" + dateTime);

        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_FIRST_NAME), firstName);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_LAST_NAME), lastname);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_COMPANY_NAME), Companyname);
        WebUI.clickElement(By.xpath(FrameworkConstants.CPRCARE_PHONE_NUMBER));
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_PHONE_NUMBER), phonenumber);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_EMAIL_ADDRESS), emailAddress);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_CREATE_PASSWORD), createpassword);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_CONFIRM_PASSWORD), confirmpassword);
    }
  
    public void cpr_enter_registration_details_with_onefield_blank(String firstName, String lastname, String companyname, String phonenumber,
            String emailaddress, String createpassword, String confirmpassword) {
        String dateTime = new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date());
        String emailAddress = emailaddress.replace("john.doe", "john.doe" + dateTime);

        String Companyname = companyname.replace("Thinktime", "Thinktime" + dateTime);

        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_FIRST_NAME), firstName);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_LAST_NAME), lastname);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_COMPANY_NAME), Companyname);
        WebUI.clickElement(By.xpath(FrameworkConstants.CPRCARE_PHONE_NUMBER));
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_PHONE_NUMBER), phonenumber);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_EMAIL_ADDRESS), emailAddress);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_CREATE_PASSWORD), createpassword);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_CONFIRM_PASSWORD), confirmpassword);
    }
    
    public void cpr_enter_existing_registration_detail(String firstName, String lastname, String companyname, String phonenumber,
            String emailaddress, String createpassword, String confirmpassword) {
    	
    	WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_FIRST_NAME), firstName);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_LAST_NAME), lastname);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_COMPANY_NAME), companyname);
        WebUI.clickElement(By.xpath(FrameworkConstants.CPRCARE_PHONE_NUMBER));
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_PHONE_NUMBER), phonenumber);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_EMAIL_ADDRESS), emailaddress);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_CREATE_PASSWORD), createpassword);
        WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_CONFIRM_PASSWORD), confirmpassword);
    	
    }
    
    public void cpr_error_validation() {
    String error_message = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.GU_CPRCARE_REGISTER_ERROR_MESSAGE)).getText();
       System.out.println("Error Message:" + error_message);
    	
    }
    
    public void cpr_click_register() throws InterruptedException {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CPRCARE_REGISTER_BUTTON));
    }    
    
    
    public void cpr_RegistrationPageValidation() {
        String expectedTitle = "Groupdiscount - American CPR Care Association";

		WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.titleIs(expectedTitle));

        String actualTitle = DriverManager.getDriver().getTitle();
        Assert.assertEquals(actualTitle, expectedTitle, 
            "Page title does not match. Expected: " + expectedTitle + " but found: " + actualTitle);
    }
    public void verifyInvalidCouponMessage() {
        By couponMessageLocator = By.xpath("//span[@id='coupon_message']");
        
        // Wait for the element to be visible
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
        WebElement messageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(couponMessageLocator));
        
        // Get the text of the element
        String actualMessage = messageElement.getText().trim();
        System.out.println("Coupon Message Displayed: " + actualMessage);
        
        // Verify the message
        String expectedMessage = "Invalid coupon code";
        if (actualMessage.equalsIgnoreCase(expectedMessage)) {
            System.out.println("✅ Coupon validation successful: " + actualMessage);
        } else {
            System.out.println("❌ Coupon validation failed. Expected: " + expectedMessage + " but found: " + actualMessage);
        }
    }
    

}
