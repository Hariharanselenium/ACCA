package com.thinktimetechno.projects.website.Multipages;

import org.openqa.selenium.By;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class CorporateResetPasswordPage {

    public void cpr_email_via_loginpage(String email) {
    	
    	WebUI.setText(By.xpath(FrameworkConstants.GU_CPRCARE_LOGIN_EMAIL), email);
    }
    
    
    public void cpr_click_reset_button() {
        WebUI.clickElement(By.xpath(FrameworkConstants.CPRCARE_CLICK_HERE_TO_RESET));
    } 
    
    
    public void cpr_send_instruction() {
        WebUI.clickElement(By.xpath(FrameworkConstants.CPRCARE_SEND_INSTRUCTION));
    }
    
    
    public void cpr_Group_Resetpassword_page_validation() throws InterruptedException {
     //   WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(15));

    	WebUI.waitForPageLoaded();
        Thread.sleep(1000);
        String actualTitle = WebUI.getPageTitle();
        Assert.assertEquals(actualTitle, "Reset Password | Groupadmin - American CPR Care Association");
    }
    

    public void cpr_Email_via_forgetpassword(String email) {
    	WebUI.clickElement(By.xpath(FrameworkConstants.CPRCARE_FORGET_PASSWORD_EMAIL));
    	WebUI.setText(By.xpath(FrameworkConstants.CPRCARE_FORGET_PASSWORD_EMAIL),email);
    }
    
    public void cpr_success_message_validation(String success) {
        String success1 = WebUI.getTextElement(By.xpath(FrameworkConstants.CPRCARE_FORGETPASSWORD_SUCCESS_MESSAGE));
        Assert.assertEquals(success1, success);
    }

    public void cpr_failure_message_validation(String failure) {
        String failure1 = WebUI.getTextElement(By.xpath(FrameworkConstants.CPRCARE_FORGETPASSWORD_FAILURE_MESSAGE));
        Assert.assertEquals(failure1, failure);
    }
    
    
    
    
    

}
