package com.thinktimetechno.projects.website.Multipages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.thinktimetechno.driver.DriverManager;
import com.thinktimetechno.keywords.WebUI;
import com.thinktimetechno.constants.FrameworkConstants;

public class CorporatePaymentPage {
	String Totalinvoice = null;
    public void apply_coupon_code(String couponcode) {
    	WebUI.setText(By.xpath(FrameworkConstants.GROUP_COUPON_CODE), couponcode);
    //	WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_APPLY_COUPON_BUTTON));
    	 WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_INVOICE_TOTAL));
    	
    }
    
    public void verifyBlankInvoiceAlert() {
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(5));

        // Wait for the alert to be present
        wait.until(ExpectedConditions.alertIsPresent());

        // Get the alert text
        String alertText = DriverManager.getDriver().switchTo().alert().getText();
        System.out.println("Alert message displayed: " + alertText);

        // Assert the alert message
        Assert.assertEquals(alertText, "Cannot submit blank invoices!", 
                "Alert message did not match expected text!");

        // Accept (close) the alert
        WebUI.alertAccept();
    }
    

    public void verifyContactInfoSavedAlert() {
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(5));

        // Wait for the alert to be present
        wait.until(ExpectedConditions.alertIsPresent());

        // Get the alert text
        String alertText = DriverManager.getDriver().switchTo().alert().getText();
        System.out.println("Alert message displayed: " + alertText);

        // Assert the alert message
        Assert.assertEquals(alertText, " Your contact information has been successfully saved.",
                "Alert message did not match expected text!");

        // Accept (close) the alert
        WebUI.alertAccept();
    }

    




    //CPR - Invoice Page Validation
    
    public void enter_purchasecode(String username) throws InterruptedException {
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_INPUT_PO_NUMBER), username);
        Totalinvoice = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_INVOICE_TOTAL));
    }

    public void click_submit_invoice_button() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_SUBMIT_INVOICE_BUTTON));
    }


    public void click_nxt() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BUTTON_NEXT_CONTAINS));
    }

    public void click_nxt1() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BUTTON_NEXT_TEXT));
    }

    public void anotheremployee() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BTN_INVITE_ANOTHER_EMPLOYEE));
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BTN_INVITE_ANOTHER_EMPLOYEE));
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BTN_INVITE_ANOTHER_EMPLOYEE));
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_BTN_INVITE_ANOTHER_EMPLOYEE));
    }

    public void msg_validation(String textMsg) {
        Assert.assertTrue(WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_H2_TITLE_INVITE)).contains(textMsg));
    }

    public void click_submitpayment() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_SUBMIT_PAYMENT_BUTTON));
    }
    
    public void click_groupcodes_reporttab() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_CODES_REPORT_TAB));
    }
    
    public void click_save_changes_button() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_SAVE_CHANGES_BUTTON));
    }
    
  
    public void edit_name_and_mobilenumber() {
    	WebUI.clearText(By.xpath(FrameworkConstants.GROUP_PROFILE_NAME));
    	WebUI.setText(By.xpath(FrameworkConstants.GROUP_PROFILE_NAME), "John Doe Tester");
    	
    	WebUI.clearText(By.xpath(FrameworkConstants.GROUP_PROFILE_MOBILE_NUMBER));
    	WebUI.setText(By.xpath(FrameworkConstants.GROUP_PROFILE_MOBILE_NUMBER), "0123456789");
    }
   
    public void click_sameasbilling() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_SAME_AS_BILLING_BUTTON));
    }
    

 
  

    public void deselectAllInvoiceCheckboxes() throws InterruptedException {
        List<WebElement> checkboxes = DriverManager.getDriver().findElements(
                By.xpath(FrameworkConstants.GROUP_CHECKBOX)
        );

        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();

        for (WebElement checkbox : checkboxes) {
            if (checkbox.isSelected()) {
            	Thread.sleep(2000);  // Small delay for stability
                // Scroll to the checkbox
                js.executeScript("arguments[0].scrollIntoView(true);", checkbox);
                // Click via JS
                js.executeScript("arguments[0].click();", checkbox);
                System.out.println("Deselected checkbox via JS: " + checkbox);
            }
        }
    }

    public String waitForInvoiceTotalText() {
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(40));

        // Wait until the element's text is "$364.99"
        wait.until(ExpectedConditions.textToBe(By.xpath(FrameworkConstants.GROUP_TOTAL_INVOICE), "$364.99"));

        // Get the element's text
        String totalText = DriverManager.getDriver().findElement(By.xpath(FrameworkConstants.GROUP_TOTAL_INVOICE)).getText();
        System.out.println("Invoice total text: " + totalText);

        // Return the text if needed
        return totalText;
    }


    public void click_invoice() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_SUBMIT_INVOICE_COURSE));
    }

    public void handleInvoiceAlert(String msg) throws InterruptedException {
        Assert.assertTrue((WebUI.alertGetText()).contains(msg));
        WebUI.alertAccept();
    }
  

    public void groupuser_view_invoice() {
      // WebUI.clickElement(By.xpath(FrameworkConstants.GU_VIEW_INVOICE));
    	Assert.assertTrue(WebUI.verifyElementClickable(By.xpath(FrameworkConstants.GU_VIEW_INVOICE)));
    }

  
    public void Corporate_billing_details(String FirstName, String LastName, String Company, String Address,
            String City, String State, String Zip) {
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_BILLING_FIRSTNAME), FirstName);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_BILLING_LASTNAME), LastName);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_BILLING_COMPANY), Company);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_BILLING_ADDRESS), Address);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_BILLING_CITY), City);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_BILLING_STATE_SELECT), State);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_BILLING_ZIP), Zip);
    }
    
    public void orderconfirmationpage_validation() {
    	WebUI.waitForPageLoaded();
        String msg = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_ORDER_CONFIRMATION_MSG));
        Assert.assertEquals(msg, "Thank you for submitting your order. Below is the transaction details:");
    }
  
    
    public void verifyCustomerInfoDetails() {
        WebDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for both elements to be visible
        WebElement nameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(FrameworkConstants.GROUP_VIEWCODE_CUSTOMER_INFO_NAME)));
        WebElement phoneElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(FrameworkConstants.GROUP_VIEWCODE_CUSTOMER_INFO_PHONENUMBER)));

        // Get the text values
        String actualName = nameElement.getText().trim();
        String actualPhone = phoneElement.getText().trim();

        System.out.println("Customer name displayed: " + actualName);
        System.out.println("Customer phone displayed: " + actualPhone);

        // Assert both values
        Assert.assertEquals(actualName, "John Doe Tester", "Customer name did not match expected text!");
        Assert.assertEquals(actualPhone, "0123456789", "Customer phone number did not match expected text!");
    }

    
    public void groupcodesreport_page_validation() {
    			Assert.assertTrue(WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_DISCOUNT_CODES_TITLE))
				.contains("GROUP DISCOUNT CODES"));

    }
    
    public void click_purchasecode() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_PURCHASE_CODES_LINK_2));
    }
    public void goupuser_purchase_page_validation() {
        String PageTitle = WebUI.getPageTitle();
        Assert.assertEquals(PageTitle, "Invoice | Groupadmin - American Health Care Academy");
    }

    public void Corporate_payment_details(String FirstNameonCard,String LastNameonCard, String CardNumber, String ExpirationMonth, String ExpirationYear,String Address, String City, String State, String Zip,
            String CVVCode) throws InterruptedException {
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_CARD_NUMBER), CardNumber);

        WebUI.selectOptionByValue(By.xpath(FrameworkConstants.GROUP_CARD_EXP_MONTH),ExpirationMonth);

        Select yearSelect = new Select(WebUI.getWebElement(By.xpath(FrameworkConstants.GROUP_CARD_EXP_YEAR)));
        yearSelect.selectByVisibleText(ExpirationYear);
        
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_CARD_CVV), CVVCode);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_BILLING_ADDRESS), Address);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_BILLING_CITY), City);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_BILLING_STATE_SELECT), State);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_BILLING_ZIP), Zip);
    }
    
    
    
    public void Corporate_shipping_details(String FirstName,String LastName, String Address, String City, String State, String Zip) throws InterruptedException {

		WebUI.setText(By.xpath(FrameworkConstants.GROUP_SHIPPING_FIRSTNAME), FirstName);
				WebUI.setText(By.xpath(FrameworkConstants.GROUP_SHIPPING_LASTNAME), LastName);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_SHIPPING_ADDRESS), Address);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_SHIPPING_CITY), City);
        WebUI.selectOptionByText(By.id(FrameworkConstants.GROUP_SHIPPING_STATE_SELECT),State);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_SHIPPING_ZIP), Zip);
    }

    public void verifypayinvoicePageDisplays() {
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(60));
        wait.until(ExpectedConditions.titleContains("Viewinvoices | Groupadmin - American CPR Care Association"));

        Assert.assertTrue(WebUI.verifyPageTitleContains("Viewinvoices | Groupadmin - American CPR Care Association"));
    }

    public void verifyalertDisplays(String error) {
        String alerttext = WebUI.alertGetText();
        System.out.println("Alert message:" + alerttext);
        if (alerttext.contains(alerttext)) {
            WebUI.alertAccept();
        }
    }
    public void errormsg_validation() {
        WebUI.waitForPageLoaded();
        String actualMsg = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_ERROR_MESSAGE)).trim();

        String expectedMsg = "Error messages:\n"
                + "* Please enter the expiration month on card.\n"
                + "* Please enter the expiration year on card.\n"
                + "* Please enter the credit card number.\n"
                + "* Please enter the CVV code.\n"
                + "* Please enter the Shipping Address where you want us to mail your certificates.\n"
                + "* Please enter the Shipping City where you want us to mail your certificates.\n"
                + "* Please enter the Shipping State where you want us to mail your certificates.\n"
                + "* Please enter the Shipping Zipcode where you want us to mail your certificates.";

        // Normalize both actual and expected (handle \r and extra spaces)
        String normalizedActual = actualMsg.replaceAll("\\r", "").trim();
        String normalizedExpected = expectedMsg.replaceAll("\\r", "").trim();

        System.out.println("=== Expected ===");
        System.out.println(normalizedExpected);
        System.out.println("=== Actual ===");
        System.out.println(normalizedActual);

        // Split by newline
        String[] expectedLines = normalizedExpected.split("\\n");
        String[] actualLines = normalizedActual.split("\\n");

        // Compare line count first
        Assert.assertEquals(actualLines.length, expectedLines.length,
                "Mismatch in number of error message lines!");

        // Validate each line individually
        for (int i = 0; i < expectedLines.length; i++) {
            String expectedLine = expectedLines[i].trim();
            String actualLine = actualLines[i].trim();
            Assert.assertEquals(actualLine, expectedLine,
                    "Mismatch found in line " + (i + 1) + ":\nExpected: " + expectedLine + "\nActual: " + actualLine);
        }
    }

    
}
