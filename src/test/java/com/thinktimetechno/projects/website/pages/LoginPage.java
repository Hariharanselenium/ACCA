package com.thinktimetechno.projects.website.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class LoginPage {
	
	
	   public void enter_login_details(String username, String password) {
	        WebUI.setText(By.xpath(FrameworkConstants.LOGIN_USERNAME_INPUT), username);
	        WebUI.setText(By.xpath(FrameworkConstants.LOGIN_PASSWORD_INPUT), password);
	    }
	   
	    public void click_login() {
	        WebUI.clickElement(By.xpath(FrameworkConstants.LOGIN_BUTTON));
	        WebUI.waitForPageLoaded();
	    }
	    public void click_reset() {
	        WebUI.clickElement(By.xpath(FrameworkConstants.RESET_PASSWORD_LINK));
	    }
	    
	
	
	
	
	
	
	

    public DashboardPage loginsingle(String email, String password) {
        WebUI.setText(By.xpath(FrameworkConstants.LOGIN_USERNAME_INPUT), email);
        WebUI.setText(By.xpath(FrameworkConstants.LOGIN_PASSWORD_INPUT), password);
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.LOGIN_BUTTON));
        return new DashboardPage();
    }

    public void click_register() {
        WebUI.clickElement(By.xpath(FrameworkConstants.REGISTER_LINK));
        WebUI.waitForPageLoaded();
    }

    public void login_page_validation() {
        String pageTitle = WebUI.getPageTitle();
        Assert.assertEquals(pageTitle, FrameworkConstants.LOGIN_PAGE_TITLE);
    }



    
    public void click_logout() {
   	  WebUI.clickElement(By.xpath(FrameworkConstants.LOGOUT_BUTTON));  	
   }
   
    public void home_page_validation() throws InterruptedException {
   	   WebUI.waitForPageLoaded();
   	   Thread.sleep(3000);
       WebUI.verifyPageTitleContains(FrameworkConstants.HOME_PAGE_TITLE);
   } 
    
    
 
    

    public void error_message_validation(String error) {
        WebElement errorElement = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.LOGIN_ERROR_MESSAGE));
        String actualError = errorElement.getText();
        Assert.assertEquals(actualError, error);
    }

  
}
