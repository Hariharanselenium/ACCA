package com.thinktimetechno.projects.website.stepdefinitions.CorporateUser;

import java.util.List;
import java.util.Map;
import org.openqa.selenium.By;
import com.thinktimetechno.hooks.TestContext;
import com.thinktimetechno.keywords.WebUI;
import com.thinktimetechno.projects.website.Multipages.CorporateCourseSelectionPage;
import com.thinktimetechno.projects.website.Multipages.CorporateDashboardPage;
import com.thinktimetechno.projects.website.Multipages.CorporateInvitePage;
import com.thinktimetechno.projects.website.Multipages.CorporateLoginPage;
import com.thinktimetechno.projects.website.Multipages.CorporatePaymentPage;
import com.thinktimetechno.projects.website.Multipages.CorporateRegistrationPage;
import com.thinktimetechno.projects.website.Multipages.CorporateResetPasswordPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Corporate_StepDefinitions {

	private CorporateDashboardPage corporatedashboardPage;
	private CorporateLoginPage corporateloginPage;
	private CorporateRegistrationPage corporateregistrationPage;
	private CorporateResetPasswordPage corporateresetpasswordPage;
	private CorporateInvitePage corporateinvitePage;
	private CorporatePaymentPage corporatepaymentpage;
	private CorporateCourseSelectionPage corporatecourseselectionpage;

	public Corporate_StepDefinitions(TestContext testContext) {
		corporatedashboardPage = testContext.getCorporateDashboardPage();
		corporateloginPage = testContext.getCorporateLoginPage();
		corporateregistrationPage = testContext.getCorporateRegistrationPage();
		corporateresetpasswordPage = testContext.getCorporateResetPasswordPage();
		corporateinvitePage = testContext.getCorporateInvitePage();
		corporatepaymentpage = testContext.getCorporatePaymentPage();
		corporatecourseselectionpage = testContext.getCorporateCourseSelectionPage();
	}

	@Given("The GroupUser navigate to {string} for Group registration")
	public void user_navigate_to_registration_page(String url) {
		WebUI.getURL(url);
	}
	
	@When("The User enters the groupadmin registration details:")
	public void the_user_enters_the_groupadmin_registration_details(io.cucumber.datatable.DataTable dataTable) {
		Map<String, String> data = dataTable.asMap(String.class, String.class);

		String firstName = data.get("First Name");
		String lastName = data.get("Last Name");
		String companyName = data.get("Company Name");
		String phoneNumber = data.get("Phone Number");
		String emailAddress = data.get("Email Address");
		String createPassword = data.get("Create Password");
		String confirmPassword = data.get("Confirm Password");
		corporateregistrationPage.cpr_enter_registration_details(firstName, lastName, companyName, phoneNumber,
				emailAddress, createPassword, confirmPassword);

	}
	
	@When("The User enters the groupadmin registration details with leaving one mandatory field blank:")
	public void the_user_enters_the_groupadmin_registration_details_with_leaving_one_mandatory_field_blank
(io.cucumber.datatable.DataTable dataTable) {
		Map<String, String> data = dataTable.asMap(String.class, String.class);

		String firstName = data.get("First Name");
		String lastName = data.get("Last Name");
		String companyName = data.get("Company Name");
		String phoneNumber = data.get("Phone Number");
		String emailAddress = data.get("Email Address");
		String createPassword = data.get("Create Password");
		String confirmPassword = data.get("Confirm Password");
		corporateregistrationPage.cpr_enter_registration_details_with_onefield_blank(firstName, lastName, companyName, phoneNumber,
				" ", createPassword, confirmPassword);

	}
	
	@When("The User enters the groupadmin registration details with existing mandatory account credentials:")
	public void the_user_enters_the_groupadmin_registration_details_with_existing_mandatory_account_credentials(io.cucumber.datatable.DataTable dataTable) {
		Map<String, String> data = dataTable.asMap(String.class, String.class);

		String firstName = data.get("First Name");
		String lastName = data.get("Last Name");
		String companyName = data.get("Company Name");
		String phoneNumber = data.get("Phone Number");
		String emailAddress = data.get("Email Address");
		String createPassword = data.get("Create Password");
		String confirmPassword = data.get("Confirm Password");
		corporateregistrationPage.cpr_enter_existing_registration_detail(firstName, lastName, companyName, phoneNumber,
				emailAddress, createPassword, confirmPassword);

	}
	
	@Then("The GroupUser should see the existing account error message")
	public void the_GroupUser_should_see_the_existing_account_error_message() {
		corporateregistrationPage.cpr_error_validation();
	}
	
	
	
	@Then("The GroupUser should see the missing field error message")
	public void group_user_should_see_the_missing_field_error_message() {
		corporateregistrationPage.cpr_error_validation();
	}
	
	
	
	@When("The GroupUser clicks on the Register button")
	public void GroupUser_clicks_on_the_register_button() throws InterruptedException {
		corporateregistrationPage.cpr_click_register();
	}

	
	@Then("The GroupUser should redirected to the groupadmin dashboard page")
	public void GroupUser_should_redirected_to_the_groupadmin_dashboard_page() {
		corporatedashboardPage.cpr_verifyDashboardPageDisplays();
	}

	
	@When("The User clicks on Register Here")
	public void the_user_clicks_on_register_here() {
		
		corporateloginPage.cpr_RegisterHere_via_LoginPage();
	}
	
	@Then("The User should redirected to the group registration page")
	public void the_user_should_redirected_to_the_group_registration_page() {
		
		corporateregistrationPage.cpr_RegistrationPageValidation();
	}
	
	@Given("The GroupUser navigates to the login page {string}")
	public void user_navigates_to_the_group_login_page1(String url) {
		WebUI.getURL(url);
	}
	
	
	@When("The GroupUser enters the following login credentials:")
	public void group_user_enters_following_login_credentials(io.cucumber.datatable.DataTable dataTable) {
		Map<String, String> data = dataTable.asMap(String.class, String.class);

		String email = data.get("Email");
		String Password = data.get("Password");
		corporateloginPage.Cpr_Groupadmin_login_details(email, Password);
	}
	
	
	@When("The GroupUser clicks the Login button")
	public void group_user_taps_on_the_login_button() {
		corporateloginPage.Cpr_Groupadmin_click_login();
	}
	
	@Then("The GroupUser should be redirected to the dashboard page")
	public void group_user_should_redirected_to_the_group_user_dashboard_page1() {
		corporatedashboardPage.cpr_verifyDashboardPageviaLogin();
	}
	
	@When("The GroupUser clicks the Logout")
	public void the_groupuser_clicks_the_logout() {
		corporatedashboardPage.cpr_click_logout();
	}
	
	@Then("The GroupUser should be redirected to the login page")
	public void the_groupuser_should_be_redirected_to_the_login_page() {
		
		corporateloginPage.loginPageValidation_via_logout();
	}
	
	
	@Then("The GroupUser should see an error message {string} on the login page")
	public void group_user_should_see_an_error_message_on_the_login_page(String error) {
		corporateloginPage.Cpr_Login_Invalid_Credentials_Validation(error);
	}
	
	
	@When("The GroupUser enters valid registered email as {string}")
	public void the_groupuser_enters_valid_registered_email_as_(String email) {
		corporateresetpasswordPage.cpr_email_via_loginpage(email);
		
	}
	
	@When("The GroupUser clicks on Click Here to Reset")
	public void the_group_user_clicks_on_click_here_to_reset() {
		corporateresetpasswordPage.cpr_click_reset_button();
	}
	
	@Then("Group user should be able to see that it is an invalid coupon")
	public void group_user_should_see_the_invalid_coupon_msg() {
		corporateregistrationPage.verifyInvalidCouponMessage();
	}
	
	@Then("The GroupUser should be redirected to the Group Reset Password page")
	public void group_user_should_be_redirected_to_the_group_reset_password_page() throws InterruptedException {
		corporateresetpasswordPage.cpr_Group_Resetpassword_page_validation();
	}
	
	@When("The GroupUser enters the Email as {string}")
	public void group_user_enters_the_email_as(String email) {
		corporateresetpasswordPage.cpr_Email_via_forgetpassword(email);
	}
	

	@When("The GroupUser enters the invalid email as {string}")
	public void group_user_enters_the_invalid_email_as(String email) {
		corporateresetpasswordPage.cpr_Email_via_forgetpassword(email);
	}
	
	@When("The GroupUser clicks the Send Instructions button")
	public void group_user_clicks_the_send_instructions_button() {
		corporateresetpasswordPage.cpr_send_instruction();
	}

	
	
	@Then("A confirmation message should be displayed as {string}")
	public void confirmation_message_should_be_displayed_as(String string) {
		corporateresetpasswordPage.cpr_success_message_validation(string);
	}
	
	
	@Then("A Confirmation text message should be displayed as {string}")
	public void confirmation_text_messages_should_be_displayed_as(String string) {
		corporateresetpasswordPage.cpr_failure_message_validation(string);
	}

	@When("GroupUser applies a coupon code {string}")
	public void group_user_applies_a_couponcode(String coupon) throws InterruptedException {
		corporatepaymentpage.apply_coupon_code(coupon);
	}
	
	
	@Then("GroupUser should redirected to the Groupadmin dashboard page")
	public void group_user_should_redirected_to_the_groupadmin_dashboard_page() {
		corporatedashboardPage.verifyDashboardPageDisplays();
	}

	@Then("Group user should be able to see that alert Cannot submit blank invoices!")
	public void group_user_should_able_tp_see_the_alert_cannot_submit_blank_invoices() {
		corporatepaymentpage.verifyBlankInvoiceAlert();
	}
	@Then("Group user should be able to see that alert The total number of courses per invoice must be at least 5!")
	public void Groupuser_should_able_to_see_that_alert_The_total_number_of_courses_per_invoice_must_be_at_least_5() {
		corporatecourseselectionpage.verifyMinimumCourseCountAlert();
	}
	
	@Then("GroupUser should be able to see the Success msg Your contact information has been successfully saved.")
	public void Groupuser_should_able_to_see_details_updated_msg() {
		corporatedashboardPage.verifyContactInfoSavedAlert();
	}

	@Then("GroupUser should redirected to the GroupUser dashboard page")
	public void group_user_should_redirected_to_the_group_user_dashboard_page() {
		corporatedashboardPage.verifyDashboardPageDisplays();
	}

	@When("GroupUser taps on the Employees tap")
	public void group_user_taps_on_the_employees_button() {
		corporatedashboardPage.employees_button();
	}

//	@Then("GroupUser should be redirected to the Employees page")
//	public void group_user_should_land_on_the_employee_page() {
//		corporatedashboardPage.verifyemployeePageDisplays();
//	}

	@When("GroupUser taps on the Export button")
	public void group_user_taps_on_the_export_button() {
		corporatedashboardPage.export_button();
	}

	@Then("The Employee file should be downloaded with prefix {string}")
	public void employee_list_download_dynamic(String expectedPrefix) {
		corporatedashboardPage.verifyAndDeleteDynamicFile(expectedPrefix);
	}

	@Then("The Employee file should be downloaded as {string}")
	public void employee_list_download(String string) throws InterruptedException {

	}

	@When("GroupUser tap on the Purchase Codes button")
	public void group_user_taps_on_the_purchasecode_button() {
		corporatepaymentpage.click_purchasecode();
	}

	@Then("GroupUser should be navigated to the Purchase Code page")
	public void group_user_should_see_Purchase_Code_page() {
		corporatepaymentpage.goupuser_purchase_page_validation();
	}

	@When("GroupUser enters billing address details:")
	public void group_user_enters_billing_credentials(io.cucumber.datatable.DataTable dataTable) {
		Map<String, String> data = dataTable.asMap(String.class, String.class);
		String FirstName = data.get("First Name");
		String LastName = data.get("Last Name");
		String Company = data.get("Company");
		String Address = data.get("Address");
		String City = data.get("City");
		String State = data.get("State");
		String Zip = data.get("Zip");
		corporatepaymentpage.Corporate_billing_details(FirstName, LastName, Company, Address, City, State, Zip);
	}

	@When("GroupUser enters the payment details:")
	public void group_user_enters_payment_credentials(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
		Map<String, String> data = dataTable.asMap(String.class, String.class);
		String FisrtNameonCard = data.get("First Name on Card");
		String LastNameonCard = data.get("Last Name on Card");
		String CardNumber = data.get("Card Number");
		String ExpirationMonth = data.get("Expiration Month");
		String ExpirationYear = data.get("Expiration Year");
		String CVVCode = data.get("CVV Code");
		String Address = data.get("Address");
		String City = data.get("City");
		String State = data.get("State");
		String Zip = data.get("Zip");

		corporatepaymentpage.Corporate_payment_details(FisrtNameonCard, LastNameonCard, CardNumber, ExpirationMonth, ExpirationYear, CVVCode, Address, City, State, Zip);
	}
	@When("GroupUser enters the shipping details:")
	public void group_user_enters_shipping_credentials(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
		Map<String, String> data = dataTable.asMap(String.class, String.class);
		String FisrtName = data.get("First Name");
		String LastName = data.get("Last Name");
		String Address = data.get("Address");
		String City = data.get("City");
		String State = data.get("State");
		String Zip = data.get("Zip");

		corporatepaymentpage.Corporate_shipping_details(FisrtName, LastName, Address, City, State, Zip);
	}
	@When("GroupUser taps the Invite New Employee button")
	public void group_user_taps_the_button() {
		corporatedashboardPage.invite_employee_button();
	}

	@Then("GroupUser should be redirected to the {string} page")
	public void group_user_should_be_redirected_to_the_page(String page) {
		corporateinvitePage.Invite_New_Employees_page_validation(page);
	}

	@Then("GroupUser should be redirected to the {string} tab")
	public void group_user_should_be_redirected_to_the_selectCourse_page(String string) {
		corporateinvitePage.Select_Courses_page_validation(string);
	}

	@Then("GroupUser should be redirected to the Confirmation page")
	public void group_user_should_be_redirected_to_the_confirmation_page() {
		corporateinvitePage.confirmation_page_validation();
	}

	@When("GroupUser enters the following employee details:")
	public void group_user_enters_the_following_employee_details(io.cucumber.datatable.DataTable dataTable) {
	    List<Map<String, String>> employeeList = dataTable.asMaps(String.class, String.class);
	    
	    for (int i = 0; i < employeeList.size(); i++) {
	        Map<String, String> data = employeeList.get(i);
	        
	        // Fill details in current row
	        corporateinvitePage.fillEmployeeDetails(i + 1, data.get("First Name"), data.get("Last Name"), data.get("Email Address"), data.get("Phone Number"));

	        // Click "Invite Another Employee" button except after last row
	        if (i < employeeList.size() - 1) {
	            WebUI.clickElement(By.xpath("//button[text()='Invite Another Employee']"));
	            WebUI.waitForElementVisible(By.xpath("(//input[@class='first_name'])[" + (i + 2) + "]"), 10);
	        }
	    }
	}



	@When("GroupUser taps the Next button")
	public void group_user_taps_the_next_button() {
		corporateinvitePage.next_button();
	}

	@When("GroupUser clicks the Next button")
	public void group_user_clicks_the_next_button() {
		corporateinvitePage.submit_assign_course_button();
	}

	@When("GroupUser selects the payment option as {string}")
	public void group_user_selects_the_payment_option_as(String string) {
		corporateinvitePage.paymentselection(string);
	}

	@When("GroupUser selects the group code")
	public void group_user_selects_the_group_code() {
		corporateinvitePage.groupcodeselection();
	}

	@Then("GroupUser should be navigated to the Invoice Payment page")
	public void group_user_should_see_the_success_message_as() {
		corporatepaymentpage.verifypayinvoicePageDisplays();
	}
	
	

	@Then("Group user should be able to see the Invoice Total")
	public void group_user_should_able_to_see_the_Invoice_Total() {
		corporatepaymentpage.waitForInvoiceTotalText();
	}
	 

	@Then("GroupUser should be navigated to the Order Confirmation page")
	public void group_user_should_see_the_Order_Confirmation_page() {
		corporatepaymentpage.orderconfirmationpage_validation();
	}
	
	@Then("GroupUser should be able to see the changes made in Group Profile")
	public void group_user_should_see_the_changes_made_in_group_profile() {
		corporatepaymentpage.verifyCustomerInfoDetails();
	}
	
	@When("GroupUser able to view the invoice")
	public void groupuser_able_to_view_the_invoice() {
		corporatepaymentpage.groupuser_view_invoice();
	}


	@Then("User should land on GroupCodes Report page")
	public void group_user_should_land_on_groupcode_report_page() {
		corporatepaymentpage.groupcodesreport_page_validation();
	}

	@Then("GroupUser should see an alert saying {string}")
	public void group_user_should_see_the_success_message_as(String string) throws InterruptedException {
		corporatepaymentpage.handleInvoiceAlert(string);
	}

	@When("GroupUser enter {string} in Purchase Order")
	public void group_user_enterPO(String code) throws InterruptedException {
		corporatepaymentpage.enter_purchasecode(code);
		Thread.sleep(5000);
	}

	@When("GroupUser tap the Pay Invoice button")
	public void group_user_submitinvoice() throws InterruptedException {
		corporatepaymentpage.click_submit_invoice_button();
	}


	@When("GroupUser clicks on Submit Payment button")
	public void group_user_tap_Submit_Payment_button() throws InterruptedException {
		corporatepaymentpage.click_submitpayment();
	}
	
	
	@When("GroupUser tap on GroupCodes Report tab")
	public void group_user_tap_groupcode_reporttab() throws InterruptedException {
		corporatepaymentpage.click_groupcodes_reporttab();
	}
	
	@When("GroupUser tap on Save Changes button")
	public void group_user_tap_on_save_changes_button() throws InterruptedException {
		corporatepaymentpage.click_save_changes_button();
	}
	
	@When("GroupUser tap on Group Profile tab")
	public void group_user_tap_group_profile_tab() throws InterruptedException {
		corporatedashboardPage.click_group_profile_tab();
	}
	
	@When("GroupUser edit the contact details")
	public void group_user_edit_the_contact_details() throws InterruptedException {
		corporatepaymentpage.edit_name_and_mobilenumber();
	}
	
	@When("GroupUser fetch all the Codes generated")
	public void group_user_fetch_allcode_generated() throws InterruptedException {
		corporatecourseselectionpage.printAllCourseCodes();
	}
	
	
	@When("GroupUser clicks on Same as billing button")
	public void group_user_tap_on_same_as_billing_button() throws InterruptedException {
		corporatepaymentpage.click_sameasbilling();
	}
	

	@When("GroupUser taps the Pay Invoice button")
	public void group_user_submit_invoice() throws InterruptedException {
		corporatepaymentpage.click_invoice();

	}

	@When("GroupUser enter quantity as {int} for {string} course")
	public void groupUserEnterQuantityForCourse(int quantity, String courseName) {
		corporatecourseselectionpage.setCourseQuantity(courseName, quantity);
	//	corporateloginPage.groupUserEnterQuantityForCourse(quantity, courseName);
	} 
	
	@When("GroupUser deselects all the checkbox of With Walletcard and With CE")
	public void groupuser_deselects_allthe_ckeckbox() throws InterruptedException {
		corporatepaymentpage.deselectAllInvoiceCheckboxes();
	}
	

	@When("GroupUser tap the Invite New Employee button")
	public void group_user_tap_the_button() {
		corporatedashboardPage.click_InviteNewEmployee();
	}

	@Then("GroupUser lands on the Invite New Employee Page")
	public void group_user_lands_on_the_invite_new_employee_page() {
		corporateinvitePage.Invite_page_validation();
	}

	@Then("GroupUser should able to see the error messages")
	public void group_user_should_see_the_error_message() {
		corporatepaymentpage.errormsg_validation();
	}


	@When("GroupUser tap the Next button")
	public void group_user_tap_the_button1() {
		corporatepaymentpage.click_nxt();
	}
	@When("GroupUser taps on the Next button")
	public void group_user_taps_the_button1() {
		corporatepaymentpage.click_nxt1();
	}
	@When("GroupUser tap the Invite Another Employee button")
	public void group_user_taps_the_InviteAnotherEmployee_button() {
		corporatepaymentpage.anotheremployee();
	}
	

	@Then("GroupUser should see a message {string}")
	public void group_user_should_see_a_message(String textMsg) {
		corporatepaymentpage.msg_validation(textMsg);
	}

}
