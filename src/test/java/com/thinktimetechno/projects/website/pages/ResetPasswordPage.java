package com.thinktimetechno.projects.website.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class ResetPasswordPage {
	public void enter_username(String username) {
		WebUI.setText(By.xpath(FrameworkConstants.RESET_PASSWORD_EMAIL), username);
	}
	public void click_Send_Instructions() {
		WebUI.clickElement(By.xpath(FrameworkConstants.SEND_INSTRUCTION));
	}
	public void success_message_validation(String success) {
		Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.RESET_PASSWORD_SUCCESS_MSG)), success);
	}
	public void failure_message_validation(String failure) {
	    Assert.assertEquals(WebUI.getTextElement(By.xpath(FrameworkConstants.RESET_PASSWORD_FAILURE_MSG)), failure);
	}
	public void Resetpassword_page_validation() {
		WebUI.waitForPageLoaded();
		String PageTitle = WebUI.getTextElement(By.xpath(FrameworkConstants.RESET_PASSWORD_PAGE_VALIDATION));
		Assert.assertEquals(PageTitle,FrameworkConstants.FORGOT_YOUR_PASSWORD);
	}


}
