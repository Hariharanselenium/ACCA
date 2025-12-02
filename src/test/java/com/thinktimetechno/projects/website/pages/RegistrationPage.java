package com.thinktimetechno.projects.website.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.driver.DriverManager;
import com.thinktimetechno.keywords.WebUI;

public class RegistrationPage {

	public void Registration_page_validation() {
		Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.REGISTER_PAGE_TITLE));
	}
	public void click_store_button() {
		WebUI.clickElementWithJs(By.xpath(FrameworkConstants.STORE_BUTTON_XPATH));	
	}
	

	public void error_validation(String error) throws InterruptedException {
		WebElement firstNameField = WebUI.getWebElement(By.name(FrameworkConstants.FIRST_NAME));
		firstNameField.clear();
		JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
		js.executeScript("arguments[0].dispatchEvent(new Event('blur'));", firstNameField);
		WebElement formElement = WebUI.getWebElement(By.tagName(FrameworkConstants.FORM));
		js.executeScript("arguments[0].submit();", formElement);
		WebElement errorElement = WebUI
				.waitForElementVisible(By.xpath(FrameworkConstants.ENTER_FIRST_NAME));
		String error_message = errorElement.getText();
		Assert.assertEquals(error_message, error);
		System.out.println("Error message captured successfully: " + error_message);
	}

	public void click_register_now() {
		WebUI.clickElementWithJs(By.id(FrameworkConstants.REGISTER_BUTTON));
		
	}
	
	public void click_ViewCartContent_button() {
		WebUI.clickElementWithJs(By.xpath(FrameworkConstants.VIEW_CART_CONTENT_XPATH));
		
	}
	


	public void click_terms_conditions() {
	//	WebUI.clickElement(By.xpath("//input[@id='opt_in_button']"));

	}

	public void enter_registration_details(String firstName, String lastname, String phonenumber, String emailaddress,
			String username, String password, String confirmpassword) {
		WebUI.setText(By.xpath(FrameworkConstants.FIRST_NAME_FIELD), firstName);
		WebUI.setText(By.xpath(FrameworkConstants.LAST_NAME_FIELD), lastname);
		WebUI.setText(By.xpath(FrameworkConstants.PHONE_NUMBER_FIELD), phonenumber);
		WebUI.setText(By.xpath(FrameworkConstants.EMAIL_ADDRESS_FIELD), emailaddress);
		WebUI.setText(By.xpath(FrameworkConstants.USERNAME_FIELD), username);
		WebUI.setText(By.xpath(FrameworkConstants.PASSWORD_FIELD), password);
		WebUI.setText(By.xpath(FrameworkConstants.CONFIRM_PASSWORD_FIELD), confirmpassword);

	}

	public void enter_registration_detail(String firstName, String lastname, String phonenumber, String emailaddress,
			String username, String password, String confirmpassword) throws InterruptedException {
		String dateTime = new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date());
		String emailAddress = emailaddress.replace("john.doe", "john.doe" + dateTime);

		String Username = username.replace("johndoe", "johndoe" + dateTime);
		WebUI.setText(By.xpath(FrameworkConstants.FIRST_NAME_FIELD), firstName);

		WebUI.getJsExecutor().executeScript(FrameworkConstants.GET_ELEMENT_BYID_FIRSTNAME);
		
		WebUI.setText(By.xpath(FrameworkConstants.LAST_NAME_FIELD), lastname);
		WebUI.clickElement(By.xpath(FrameworkConstants.PHONE_NUMBER_FIELD));
		WebUI.setText(By.xpath(FrameworkConstants.PHONE_NUMBER_FIELD), phonenumber);

		WebUI.setText(By.xpath(FrameworkConstants.EMAIL_ADDRESS_FIELD), emailAddress);

		WebUI.setText(By.xpath(FrameworkConstants.USERNAME_FIELD), Username);
		WebUI.setText(By.xpath(FrameworkConstants.PASSWORD_FIELD), password);
		WebUI.setText(By.xpath(FrameworkConstants.CONFIRM_PASSWORD_FIELD), confirmpassword);
	}
	

	
	public void enter_registration_with_group_code_detail(String firstName, String lastname, String phonenumber, String emailaddress,
			String username, String password, String confirmpassword, String groupCode) throws InterruptedException {
		String dateTime = new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date());
		String emailAddress = emailaddress.replace("john.doe", "john.doe" + dateTime);

		String Username = username.replace("johndoe", "johndoe" + dateTime);
	//	WebUI.waitForPageLoaded();
	//	Register - American Health Care Academy
	//	WebUI.clickElement(By.xpath(FrameworkConstants.FIRST_NAME_FIELD));
		WebUI.setText(By.xpath(FrameworkConstants.FIRST_NAME_FIELD), firstName);

		WebUI.getJsExecutor().executeScript(FrameworkConstants.GET_ELEMENT_BYID_FIRSTNAME);
		
		WebUI.setText(By.xpath(FrameworkConstants.LAST_NAME_FIELD), lastname);
		WebUI.clickElement(By.xpath(FrameworkConstants.PHONE_NUMBER_FIELD));
		WebUI.setText(By.xpath(FrameworkConstants.PHONE_NUMBER_FIELD), phonenumber);

		WebUI.setText(By.xpath(FrameworkConstants.EMAIL_ADDRESS_FIELD), emailAddress);

		WebUI.setText(By.xpath(FrameworkConstants.USERNAME_FIELD), Username);
		WebUI.setText(By.xpath(FrameworkConstants.PASSWORD_FIELD), password);
		WebUI.setText(By.xpath(FrameworkConstants.CONFIRM_PASSWORD_FIELD), confirmpassword);
		
		WebUI.waitForElementClickable(By.xpath("//div[@id='corporate_code']/input"),10);
		WebUI.clickElementWithJs(By.xpath("//div[@id='corporate_code']/input"));
//		FrameworkConstants.CPR_GROUP_CODE
		WebUI.setText(By.xpath("//div[@id='corporate_code']/input"), groupCode);
		}
	
	
	
	public void re_enter() throws InterruptedException{
		WebUI.clickElement(By.xpath(FrameworkConstants.CHANGE_BUTTON));
		
		WebUI.setText(By.xpath(FrameworkConstants.CC_CVV), "12345");
		WebUI.setText(By.xpath(FrameworkConstants.CARD_NUMBER), "4242424242424242");
		WebUI.clickElementWithJs(By.xpath(FrameworkConstants.SAVE_BUTTON_XPATH));
		   Thread.sleep(10000);
		
	}

	public void enter_registration_detail_with_code(String firstName, String lastname, String phonenumber, String emailaddress,
			String username, String password, String confirmpassword, String Code) throws InterruptedException {
		String dateTime = new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date());
		String emailAddress = emailaddress.replace("john.doe", "john.doe" + dateTime);

		String Username = username.replace("johndoe", "johndoe" + dateTime);

		WebUI.setText(By.xpath(FrameworkConstants.FIRST_NAME_FIELD), firstName);

		WebUI.getJsExecutor().executeScript(FrameworkConstants.GET_ELEMENT_BYID_FIRSTNAME);

		WebUI.setText(By.xpath(FrameworkConstants.LAST_NAME_FIELD), lastname);
		WebUI.clickElement(By.xpath(FrameworkConstants.PHONE_NUMBER_FIELD));
		WebUI.setText(By.xpath(FrameworkConstants.PHONE_NUMBER_FIELD), phonenumber);

		WebUI.setText(By.xpath(FrameworkConstants.EMAIL_ADDRESS_FIELD), emailAddress);

		WebUI.setText(By.xpath(FrameworkConstants.USERNAME_FIELD), Username);
		WebUI.setText(By.xpath(FrameworkConstants.PASSWORD_FIELD), password);
		WebUI.setText(By.xpath(FrameworkConstants.CONFIRM_PASSWORD_FIELD), confirmpassword);
		WebUI.setText(By.xpath(FrameworkConstants.AUTH_CODE_FIELD), Code);
	}
	public void error_validation() throws InterruptedException {
		WebElement firstNameField = WebUI.getWebElement(By.name(FrameworkConstants.FIRST_NAME));

		String fieldValue = firstNameField.getAttribute("value");

		if (fieldValue == null || fieldValue.trim().isEmpty()) {
			System.out.println("=== The First Name field is empty ===");
		} else {
			System.out.println("=== The First Name field contains: === " + fieldValue);
		}
	}

	public void error_validation_existing_account() {
		String PageTitle = WebUI.getPageTitle();
		Assert.assertEquals(PageTitle, FrameworkConstants.REGISTER_PAGE_TITLE);
	}

	public void enter_existing_registration_details(String firstName, String lastname, String phonenumber,
			String emailaddress, String username, String password, String confirmpassword) {

		WebUI.setText(By.xpath(FrameworkConstants.FIRST_NAME_FIELD), firstName);
		WebUI.setText(By.xpath(FrameworkConstants.LAST_NAME_FIELD), lastname);
		WebUI.setText(By.xpath(FrameworkConstants.PHONE_NUMBER_FIELD), phonenumber);
		WebUI.setText(By.xpath(FrameworkConstants.EMAIL_ADDRESS_FIELD), emailaddress);
		WebUI.setText(By.xpath(FrameworkConstants.USERNAME_FIELD), username);
		WebUI.setText(By.xpath(FrameworkConstants.PASSWORD_FIELD), password);
		WebUI.setText(By.xpath(FrameworkConstants.CONFIRM_PASSWORD_FIELD), confirmpassword);

	}
	
	public void verifyregistrationPageDisplays() {
		WebUI.waitForPageLoaded();
		WebDriverWait wait=new WebDriverWait(DriverManager.getDriver(),Duration.ofSeconds(60));
	wait.until(ExpectedConditions.titleContains(FrameworkConstants.QUIZ_EXPRESS_PAGE_TITLE));
		
		Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.QUIZ_EXPRESS_PAGE_TITLE));
	}
}
