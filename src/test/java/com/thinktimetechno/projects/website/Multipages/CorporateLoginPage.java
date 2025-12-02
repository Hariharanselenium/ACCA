package com.thinktimetechno.projects.website.Multipages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.driver.DriverManager;
import com.thinktimetechno.keywords.WebUI;

public class CorporateLoginPage {

  
    //CPRCARE_GROUPUSER
    
     // LOGIN
     
     public void Cpr_Groupadmin_login_details(String email, String password) {
     	WebUI.waitForPageLoaded();
     	WebUI.waitForElementVisible(By.xpath(FrameworkConstants.GU_CPRCARE_LOGIN_EMAIL),10);
         WebUI.setText(By.xpath(FrameworkConstants.GU_CPRCARE_LOGIN_EMAIL), email);
         WebUI.setText(By.xpath(FrameworkConstants.GU_CPRCARE_LOGIN_PASSWORD), password);
     }

     
     public void Cpr_Groupadmin_click_login() {
         WebUI.clickElement(By.xpath(FrameworkConstants.GU_CPRCARE_LOGIN_REGISTER_BUTTON));
     }

     public void Cpr_Login_Invalid_Credentials_Validation(String error) {
         String error1 = WebUI.getTextElement(By.xpath(FrameworkConstants.GU_CPR_LOGIN_INVALID_PASSWORD_MESSAGE));
         Assert.assertEquals(error1, error);
     }
     
     
     public void loginPageValidation_via_logout() {
        	WebUI.waitForPageLoaded();
         WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(60));
         wait.until(ExpectedConditions.titleContains("Login | Groupadmin - American CPR Care Association"));

         Assert.assertTrue(WebUI.verifyPageTitleContains("Login | Groupadmin - American CPR Care Association"));
     }
     
     
     public void cpr_RegisterHere_via_LoginPage() {
    	WebUI.clickElement(By.xpath(FrameworkConstants.GU_CPRCARE_REGISTER_HERE_VIA_lOGINPAGE));
    
     }
     
     
}
