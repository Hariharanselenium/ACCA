package com.thinktimetechno.projects.website.stepdefinitions.SingleUser;


import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.hooks.TestContext;
import com.thinktimetechno.keywords.WebUI;
import com.thinktimetechno.projects.website.Multipages.CorporateCourseSelectionPage;
import com.thinktimetechno.projects.website.pages.AddonsShopPage;
import com.thinktimetechno.projects.website.pages.BillingPage;
import com.thinktimetechno.projects.website.pages.CheckoutPage;
import com.thinktimetechno.projects.website.pages.CourseSelectionPage;
import com.thinktimetechno.projects.website.pages.DashboardPage;
import com.thinktimetechno.projects.website.pages.FieldOfStudyPage;
import com.thinktimetechno.projects.website.pages.LoginPage;
import com.thinktimetechno.projects.website.pages.PaymentPage;
import com.thinktimetechno.projects.website.pages.QuizPage;
import com.thinktimetechno.projects.website.pages.RegistrationPage;
import com.thinktimetechno.projects.website.pages.ResetPasswordPage;
import com.thinktimetechno.projects.website.pages.ShippingPage;
import com.thinktimetechno.projects.website.pages.TypeOfProfessionPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Single_User_StepDefinitions {

	private DashboardPage dashboardPage;
	private LoginPage loginPage;
	private RegistrationPage registrationPage;
	private ResetPasswordPage resetpasswordPage;
	private FieldOfStudyPage fieldOfStudyPage;
	private AddonsShopPage addonsShopPage;
	private ShippingPage shippingPage;

	private CheckoutPage checkoutPage;

	private TypeOfProfessionPage typeOfProfessionPage;
	private CourseSelectionPage courseSelectionPage;
	private QuizPage quizpage;
	private PaymentPage paymentPage;
	private BillingPage billingPage;

	public Single_User_StepDefinitions(TestContext testContext) {
		dashboardPage = testContext.getDashboardPage();
		checkoutPage = testContext.getCheckoutPage();
		loginPage = testContext.getLoginPage();
		registrationPage = testContext.getRegistrationPage();
		resetpasswordPage = testContext.getResetPasswordPage();
		fieldOfStudyPage = testContext.getFieldOfStudyPage();
		typeOfProfessionPage = testContext.getTypeOfProfessionPage();
		courseSelectionPage = testContext.getCourseSelectionPage();
		quizpage = testContext.getQuizPage();
		paymentPage = testContext.getPaymentPage();
		billingPage = testContext.getBillingPage();
		addonsShopPage = testContext.getAddonsShopPage();
		shippingPage = testContext.getShippingPage();
	
	}

	@Given("User navigate to {string} for SingleUser registration")
	public void user_navigate_to_for_single_user_registration(String url) {
		WebUI.getURL(url);
	}

	@Given("User navigate to {string}")
	public void user_navigate_to_for_single(String url) {
		WebUI.getURL(url);
	}
	
	@Given("User navigates to the login page {string}")
	public void user_navigates_to_the_login_page(String url) {
		WebUI.getURL(url);
	}
	
	@When("User enters the following valid registration details:")
	public void user_enters_the_following_valid_registration_details(DataTable dataTable) throws InterruptedException {

		Map<String, String> data = dataTable.asMap(String.class, String.class);

		String firstName = data.get("First Name");
		String lastName = data.get("Last Name");
		String phoneNumber = data.get("Phone Number");
		String emailAddress = data.get("Email Address");
		String username = data.get("Username");
		String password = data.get("Password");
		String confirmPassword = data.get("Confirm Password");
		registrationPage.enter_registration_detail(firstName, lastName, phoneNumber, emailAddress, username, password,
				confirmPassword);
	}	
	
	@When("User enters the following valid registration details with leaving one mandatory field blank")
	public void user_enters_the_following_valid_registration_details_with_leaving_one_mandatory_field_blank(
			io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
		Map<String, String> data = dataTable.asMap(String.class, String.class);
		String firstName = data.get("First Name");
		String lastName = data.get("Last Name");
		String phoneNumber = data.get("Phone Number");
		String emailAddress = data.get("Email Address");
		String username = data.get("Username");
		String password = data.get("Password");
		String confirmPassword = data.get("Confirm Password");
		registrationPage.enter_registration_detail("", lastName, phoneNumber, emailAddress, username, password,
				confirmPassword);

	}
	
	@When("User enters the following valid existing registration details:")
	public void user_enters_the_following_valid_existing_registration_details(
			io.cucumber.datatable.DataTable dataTable) {

		Map<String, String> data = dataTable.asMap(String.class, String.class);

		String firstName = data.get("First Name");
		String lastName = data.get("Last Name");
		String phoneNumber = data.get("Phone Number");
		String username = data.get("Username");
		String emailAddress = data.get("Email Address");
		String password = data.get("Password");
		String confirmPassword = data.get("Confirm Password");

		registrationPage.enter_existing_registration_details(firstName, lastName, phoneNumber, emailAddress, username,
				password, confirmPassword);
	}
	
	@When("User enters the following valid registration with group code details:")
	public void user_enters_the_following_valid_registration_with_group_code_details(DataTable dataTable) throws InterruptedException {

		Map<String, String> data = dataTable.asMap(String.class, String.class);

		String firstName = data.get("First Name");
		String lastName = data.get("Last Name");
		String phoneNumber = data.get("Phone Number");
		String emailAddress = data.get("Email Address");
		String username = data.get("Username");
		String password = data.get("Password");
		String confirmPassword = data.get("Confirm Password");
		String groupCode = CorporateCourseSelectionPage.GroupCODES.get(0);
		
		registrationPage.enter_registration_with_group_code_detail(firstName, lastName, phoneNumber, emailAddress, username, password,
				confirmPassword, groupCode);

	}

	@When("User agrees to the Terms and Privacy Policy")
	public void user_agrees_to_the_terms_and_privacy_policy() {
		registrationPage.click_terms_conditions();
	}
	
	@When("User clicks on the Register Now button")
	public void user_clicks_on_the_register_now_button() {
		registrationPage.click_register_now();
	}
	
	@Then("User should redirected to the dashboard Page")
	public void the_user_should_redirected_to_the_dashboard() throws InterruptedException {

		dashboardPage.verifyDashboardPageDisplays();
	}
	
	@Then("User should see an error message")
	public void user_should_see_an_error_message() throws InterruptedException {
		registrationPage.error_validation();
	}

	@Then("User should not be navigated to the dashboard page")
	public void user_should_not_be_navigated_to_the_dashboard_page() {
		dashboardPage.verify_notDashboardPageDisplays();

	}
	@Then("User should redirected to the dashboard Page using group code")
	public void the_user_should_redirected_to_the_dashboard_using_group_code() throws InterruptedException {
		dashboardPage.verifyDashboardPageusing_groupcode();
	}

	
	@Then("User should see the enrolled courses associated with the group code")
	public void userShouldSeeTheEnrolledCoursesAssociatedWithTheGroupCode() {
		dashboardPage.enrolledCourse_viaGroupCode();
	}

	@When("User enters valid login credentials:")
	public void user_enters_valid_login_credentials(io.cucumber.datatable.DataTable dataTable) {
		Map<String, String> data = dataTable.asMap(String.class, String.class);
		String username = data.get("Username");
		String password = data.get("Password");
		loginPage.enter_login_details(username, password);
		
	}
	
	@When("User enters invalid login credentials:")
	public void user_enters_invalid_login_credentials(io.cucumber.datatable.DataTable dataTable) {
		Map<String, String> data = dataTable.asMap(String.class, String.class);
		String username = data.get("Username");
		String password = data.get("Password");
		loginPage.enter_login_details(username, password);
	}
	

	@When("User clicks on the Login button")
	public void user_clicks_on_the_login_button() {
		loginPage.click_login();
	}
	@Then("User should see an error message {string}")
	public void user_should_see_an_error_message(String error) {
		loginPage.error_message_validation(error);
	}
	@When("User clicks on Click Here to Reset")
	public void user_clicks_on() {
		loginPage.click_reset();
	}
	@Then("User should redirected to the Reset Password page")
	public void user_should_redirected_to_the_reset_password_page() {
		resetpasswordPage.Resetpassword_page_validation();
	}
	@When("User enter the Invalid Username\\/Email as {string}")
	public void user_enter_the_Invalid_username_email_as(String username) {
		resetpasswordPage.enter_username(username);
	}
	
	@When("User hit the Send Instructions")
	public void user_hit_the_send_instructions() {
		resetpasswordPage.click_Send_Instructions();
	}

	@Then("User should see the message {string}")
	public void user_should_see_the_message(String success) {
		resetpasswordPage.success_message_validation(success);
	}
	@Then("User should see the failure message {string}")
	public void user_should_see_the_failure_message(String failure) {
		resetpasswordPage.failure_message_validation(failure);
	}
	@When("User clicks on the Store button")
	public void clicksontheStorebutton() {
		registrationPage.click_store_button();
	}
	
	@When("User adds the {string} to the cart")
	public void user_tap_on_cart_button(String manual) {
		addonsShopPage.addmanual(manual);	
	}
	
	@Then("User should redirected to the Store Page")
	public void user_lands_on_store_page() {
		addonsShopPage.verify_Storepage();
	}
	
	@When("User taps on Proceed to Checkout button")
	public void user_taps_on_proceed_to_thecheckout_button() {
		checkoutPage.Proceed_to_Checkout_cardpage();
	}
	@Then("User lands on the Checkout Page")
	public void user_lands_on_the_checkout() throws InterruptedException {
		checkoutPage.verify_checkoutPageDisplays();
	}
	@When("User enters the payment details:")
	public void user_enters_the_payment_details(DataTable dataTable) throws InterruptedException {

		Map<String, String> data = dataTable.asMap(String.class, String.class);
		String cardNumber = data.get("Card Number");
		String expirationMonth = data.get("ExpirationMonth");
		String expirationYear = data.get("ExpirationYear");
		String CVV = data.get("CVV Code");
		String FullNameonCard = data.get("Full Name on Card");
		String BillingAddress = data.get("Billing Address");
		String BillingCity = data.get("Billing City");
		String BillingState = data.get("Billing State");
		String BillingZip = data.get("Billing Zip");
		paymentPage.enter_payment_detail(cardNumber,expirationMonth,expirationYear, CVV, FullNameonCard, BillingAddress, BillingCity, BillingState, BillingZip);

	}
	
	@When("User clicks on Save button")
	public void user_clicks_on_save_button() throws InterruptedException {
		paymentPage.click_save();
	}
	
	@When("User enters shipping address details:")
	public void user_enters_the_shipping_details(DataTable dataTable) throws InterruptedException {

		Map<String, String> data = dataTable.asMap(String.class, String.class);

		String FirstName = data.get("First Name");
		String LastName = data.get("Last Name");
		String company = data.get("Company");
		String address = data.get("Address");
		String city = data.get("City");
		String state = data.get("State");
		String zip = data.get("Zip");
		shippingPage.enter_shipping_detail(FirstName, LastName, company, address, city, state, zip);
	}

	@When("User clicks on the Save button")
	public void user_clicks_on_the_save_button() throws InterruptedException {
		shippingPage.click_the_save();
	}
	
	@When("User tap on Submit Order button")
	public void user_clicks_on_the_submitorder_button() {
		shippingPage.click_submitorder();
	}
	@Then("User lands on the ThankYou Page")
	public void user_lands_on_the_ThankYou() throws InterruptedException {
		courseSelectionPage.verify_thanksPageDisplays();
	}
	
	@Then("User is on the Are you a Healthcare Provider? page")
	public void user_is_on_the_page() throws InterruptedException {
		fieldOfStudyPage.verify_fieldofstudytab();
	}
	
	@When("User selects {string}")
	public void user_selects(String page) {
		fieldOfStudyPage.select_healthcare_provider(page);
	}
	@Then("User should be navigated to the Please choose your profession page")
	public void user_should_be_navigated_to_the_profession_page() throws InterruptedException {
		typeOfProfessionPage.verify_typeofprofessiontab();
	}
	
	@When("User selects the Course Combo as {string}")
	public void user_selects_the_course_combo_as(String profession) throws InterruptedException {
		typeOfProfessionPage.select_profession(profession);
	}
	
	@Then("User should be navigated to the Course Selection page")
	public void user_should_be_navigated_to_the_course_page() throws InterruptedException {
		courseSelectionPage.verify_course_tab();
	}
	
	@When("User taps on the Take Quiz button")
	public void user_taps_on_the_button() {
		quizpage.click_quiz_button();
	}
	
	@Then("User lands on the {string} Quiz Page")
	public void user_lands_on_quiz_page(String courseType) {
	    quizpage.verify_quiz_PageDisplays(courseType);
	}
	@When("User attends all the {int} questions with some wrong answer")
	public void user_attends_all_the_wrongquestions(Integer int1) throws InterruptedException {
		quizpage.question_and_wronganswer();
	}
	
	@When("User taps on the Submit Quiz button")
	public void user_taps_on() throws InterruptedException {
		quizpage.submitQuiz();
	}
	@Then("User lands on the Quiz Fail Page")
	public void user_lands_on_the_quiz_fail_page() throws InterruptedException {
		quizpage.verify_failedquizPageDisplays();
	}
	@Then("User should be able to see the fail message as {string}")
	public void user_should_be_able_to_see_the_fail_message_as(String msg) {
		quizpage.verify_failedquizDisplays(msg);
	}
	@When("User Tap on RE-ATTEMPT QUIZ button")
	public void user_taps_on_the_reattemptquiz_button() throws InterruptedException {
		quizpage.click_reattemptquiz_button();
	}
	 @When("User attends all the 30 questions for All Course Combo")
	 public void user_attends_all_the_30_questions_for_all_course_combo() throws InterruptedException {
	    quizpage.answer_all_questions();
	 }
	 @Then("User lands on the Quiz Success Page")
		public void user_quiz_lands_on_the_() throws InterruptedException {
			quizpage.verify_quizsuccessPageDisplays();
		}
	 
		@Then("User lands on quiz Page")
		public void user_lands_on_page_() throws InterruptedException {
			quizpage.verify_quiz2PageDisplays();
		}
		
		@When("User attends the remaining 8 questions")
		public void userAttendsRemaining8Questions() throws InterruptedException {
			Thread.sleep(5000);
			quizpage.answerQuestionsFrom13To20();
		}
		@Then("User lands on the Success Quiz Page")
		public void user_quiz_lands_on_the_success() throws InterruptedException {
			quizpage.verify_successquizPageDisplays();
		}
	
		@When("User taps on Next button on the page")
		public void user_taps_on_next() throws InterruptedException {
			paymentPage.select_next();
		}
		
		@Then("User lands on the Payment Page")
		public void user_land_on_payement_page() throws InterruptedException {
			paymentPage.verify_paymentPageDisplays();
		}
	
		@When("User enters the following payment card details:")
		public void user_enters_the_following_payment_card_details(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
			Map<String, String> data = dataTable.asMap(String.class, String.class);
		//	String fullName = data.get("Full Name");
			String cardnumber = data.get("Card Number");
			String expirationmonth = data.get("Expiration Month");
			String expirationyear = data.get("Expiration Year");
			String cvv = data.get("CVV");
			//String zip = data.get("ZIP");
			String cardname = data.get("CardName");
			paymentPage.payment_details(cardnumber, expirationmonth, expirationyear,cvv, cardname);
		}
		@When("User taps on continue button")
		public void user_taps_on_next_button() throws InterruptedException {
			paymentPage.click_next_button();
		}
		@Then("User should be able to see the message as {string}")
		public void user_quiz_lands_on(String msg) throws InterruptedException {
			quizpage.verify_successquizDisplays(msg);
		}
		
		@When("User enters the following shipping and billing details:")
		public void user_enters_the_following_shipping_and_billing_details(io.cucumber.datatable.DataTable dataTable) {
			Map<String, String> data = dataTable.asMap(String.class, String.class);

			String FirstName = data.get("First Name");
			String LastName = data.get("Last Name");
			String Address = data.get("Address Line 1");
			String city = data.get("City");
			String state = data.get("State");
			String zipcode = data.get("Zip Code");
			String country = data.get("Country");
			billingPage.billing_details(FirstName, LastName, Address, city, state, zipcode, country);

		}
		
		@When("User taps on the Same as Billing Address radio button")
		public void user_taps_on_the_same_as_billing_address_radio_button() {
			billingPage.click_sameasbilling_button();
		}
		@When("User taps on the Submit Payment button")
		public void user_taps_on_submit_payment_button() throws InterruptedException {
			billingPage.click_submitbilling_button();
		}
		@When("User enters the Coupon Code {string}")
		public void user_enters_on_couponcode(String coupon) throws InterruptedException {
			paymentPage.couponcode(coupon);

		}
		
		@When("User clicks the Take Quiz button in the dashboard")
		public void the_user_clicks_the_take_quiz_button_in_the_dashboard() {
		    dashboardPage.clickTakeQuizButton();
		}
		
		@Then("User lands on the Continuous Education Credits and Course Renewal Page")
		public void user_lands_on_the_continuous_education_credits_and_course_renewal_page() {
			dashboardPage.verifyContinuousEducationPageDisplays();
		}
		@Then("User lands on the Billing and Shipping Address Page")
		public void user_lands_on_the_billing_and_shipping_address_page() {
			billingPage.verify_billingPageDisplays();
		}
		@When("User taps on I Accept")
		public void user_taps_on_the_I_accept() throws InterruptedException {
			dashboardPage.i_click_accept();
		}
		@Then("User lands on the Congratulations Page")
		public void user_land_on_congratulation_page() throws InterruptedException {
			dashboardPage.verify_thankyouPageAndCloseOtherTabs();	
		}
		@When("User taps on the Continue button")
		public void user_taps_on_the_continue_button() throws InterruptedException {
			dashboardPage.click_continue_button();
		}
		@Then("User lands on American Healthcare Academy Reviews window")
		public void user_lands_on_american_healthcare_academy_reviews_window() {
		  dashboardPage.american_healthcare_review_window();
		}
		@Then("User lands on the Learntastic Page and fill the popup details")
		public void user_lands_on_the_learntastic_page_and_fill_the_popup_details() {
			dashboardPage.popupSelect("Pharmacist");
			dashboardPage.clickSaveButton();
		}
		@When("User taps on Course Catalog")
		public void user_taps_on_course_catalog() {
			dashboardPage.clickCourseCatalog();
		}
		
		@When("User searches the {string} course in the search bar")
		public void User_searches_the_course_in_the_search_bar(String courseName) throws InterruptedException {
			dashboardPage.search(courseName);
		}
		@When("User adds the course to the cart")
		public void User_add_the_course_in_cart() {
			courseSelectionPage.addtocart();
		}
	
		@When("User taps on the Proceed To Checkout button")
		public void User_taps_on_the_proceed_to_checkout_button() {
			courseSelectionPage.checkoutbutton();
		}
		
		@Then("User lands on Cart Information Page")
		public void user_lands_on_cart_information_page() {
			dashboardPage.verifyCartInformationPageDisplays();
		}
	
		
		@When("User enter the Invalid Coupon as {string}")
		public void user_enter_the_invalid_coupon_as(String string) {
			paymentPage.invalidcouponcode(string);
		}
	
		@When("User tap on the Proceed to Checkout button")
		public void user_tap_on_proceed_to_thecheckout_button() {
			dashboardPage.Proceed_to_Checkout_card();
		}
	
		@Then("User should able to see the message as {string}")
		public void user_should_able_to_see_the_message_as(String string) {
			paymentPage.verify_invalidcouponDisplays(string);
		}
		@Then("User lands on Checkout Page")
		public void user_lands_on_checkout_page() throws InterruptedException {
			paymentPage.verify_checkoutPageDisplays();
		}
		@When("User enters the card details:")
		public void user_enters_the_card_details(io.cucumber.datatable.DataTable dataTable) {
			Map<String, String> data = dataTable.asMap(String.class, String.class);
			String cardnumber = data.get("Card Number");
			String expirationdate = data.get("Expiration Date");
			String cvv = data.get("CVV");
			paymentPage.card_details(cardnumber, expirationdate, cvv);

		}
		@When("User selects the Country name as {string}")
		public void user_selects_the_country_name_as(String countryName) {
			paymentPage.country_details(countryName);
		}

		@When("User tap on Pay Now button")
		public void user_tap_on_pay_now_button() {
			dashboardPage.Pay_Now();
		}
		@Then("User lands on the Thank You Page")
		public void user_lands_on_the_thank_you_page() {
			paymentPage.verify_thankyouDisplays();
		}

		@When("User clicks on the more options")
		public void user_clicks_on_the_more_options() {
		    dashboardPage.moreoptions();
		}
		@When("User clicks on the download CE certificate")
		public void user_clicks_on_the_download_ce_certificate() {
			dashboardPage.downloadCEcertificate();
		}
		@When("User fill Evaluation form to download the certificate")
		public void user_fill_evaluation_form_to_download_the_certificate() {
			dashboardPage.evaluationFormFill();
		}
		
		@Then("User able to see the downloaded certificate")
		public void user_able_to_see_the_downloaded_certificate() throws InterruptedException {
		    dashboardPage.certificateassertion();
		}
	
		@When("User Tap on Hands-on kit")
		public void tap_on_handon_kit() {
			courseSelectionPage.tap_handson();
		} 
		@Then("User lands on Hands-on Kit Page")
		public void user_lands_handson_kirpage() throws InterruptedException {
			billingPage.verify_hands_onkit_PageDisplays();
		}
	
		@When("User available selects the date")
		public void select_date()  {
			billingPage.user_selects_date();
		} 
		@When("User taps on Purchase Hands-on Training")
		public void purchase_hands_on_training() throws InterruptedException {
			billingPage.click_PurchaseHandsonTraining_button();
		}
	
		@When("User taps on Proceed to Checkout button in card page")
		public void user_taps_on_proceed_to_thecheckout_button2() {
			checkoutPage.Proceed_to_Checkout_cardpage2();
		}
	
		@When("User taps Download Wallet Card button for the course")
		public void user_taps_Download_Wallet_Cardbutton_for_the_course() throws InterruptedException {
		     dashboardPage.downloadWalletBtn();
		}

		@Then("User able to see the downloaded wallet card")
		public void user_able_to_see_the_downloaded_wallet_card() throws InterruptedException {
		    dashboardPage.verify_downloaded_wallet_card();   
		}
		@Then("User is on the Are you a Healthcare Provider? Page")
		public void user_is_on_the_Healthcarepage() throws InterruptedException {
			fieldOfStudyPage.verify_AreyouHealthcareProvidertab();
		}
		@When("User tab on the No - I don’t need this course")
		public void user_tab_on_the_no_i_dont_need_this_course() {
			WebUI.clickElement(By.xpath("//a[text()=\"No - I don’t need this course\"]"));
		}

		@Then("User should be navigated to the CPR & First Aid Course Selection page")
		public void user_should_be_navigated_to_the_CPR_First_Aid_Course_Selection_page() throws InterruptedException {
			dashboardPage.verify_course_tab01();
		}
		@When("User attends all the {int} questions for {string}")
		public void user_attends_all_the_questions(Integer questionCount, String courseType) throws InterruptedException {
		    quizpage.answer_all_questions(courseType, questionCount);
			
		}
	
		@When("User tab on the CPR Course Only")
		public void user_tab_on_the_cpr_course_only() throws InterruptedException {
			dashboardPage.CPR_course_select();
		}
		@Then("User should be navigated to the CPR Course Selection page")
		public void user_should_be_navigated_to_the_CPR_course_page() throws InterruptedException {
			dashboardPage.verify_course_tab02();
		}
	
		 @When("User navigates through all courses and validates each chapter title:")
		    public void navigateAndValidateCourses(DataTable dataTable) throws InterruptedException {
		        // Convert DataTable to List of course names
		        List<String> courseNames = dataTable.asMaps(String.class, String.class)
		                                           .stream()
		                                           .map(row -> row.get("CourseName"))
		                                           .toList();

		            dashboardPage.validateCourseChapters(courseNames);  
		    }
		
		
			@When("User clicks on the Student Profile from the main menu")
		    public void User_clicks_on_the_Student_Profile_from_the_main_menu() throws InterruptedException {
				dashboardPage.student_profile();
			}
		
			@When("User updates the following mailing information:")
			public void User_updates_the_following_mailing_information(io.cucumber.datatable.DataTable dataTable) {
		        Map<String, String> data = dataTable.asMap(String.class, String.class);
		        
		        String emailAddress = data.get("Email Address");
		        String phoneNumber = data.get("Phone Number");
		        String mailingAddress = data.get("Mailing Address");
		        String city = data.get("City");
		        String state = data.get("State");
		        String zipCode = data.get("Zip Code");

		        dashboardPage.update_mailing_information(emailAddress, phoneNumber, mailingAddress,
		                 city, state, zipCode);
			}
		
			@When("User clicks on the Save Changes button")
			public void user_clicks_on_save_changes_button() {
				dashboardPage.save_changes_mailing_information();
				
			}
		
			@When("User clicks on the OK button in the confirmation dialog")
			public void user_clicks_on_ok_button_in_confirmation_dialog() {
				dashboardPage.studentProfile_alert();
			}
		
			@When("User updates the password details:")
			public void user_updates_the_password_details(io.cucumber.datatable.DataTable dataTable) {
			    Map<String, String> data = dataTable.asMap(String.class, String.class);

			    String currentPassword = data.get("Current Password");
			    String newPassword = data.get("New Password");
			    String confirmPassword = data.get("Confirm Password");
			    dashboardPage.update_password_details(currentPassword, newPassword, confirmPassword);
			}
		
			@When("User clicks on the Save Changes button in the password section")
			public void user_clicks_on_save_changes_button_in_password_section() {	
				dashboardPage.save_changes_password_update();
			}
		
			@Then("User should see the message Your password has been successfully updated")
			public void user_should_see_password_success_message() {
				dashboardPage.passwordUpdateValidtion();
			}
		
//			   @When("User enters new group code as {string}")
//				public void user_enters_new_group_code_as(String groupCode) {
//				   dashboardPage.enter_group_code(groupCode);
//				}
			   
			   @When("User enters new group code")
				public void user_enters_new_group_code() {
				   dashboardPage.enter_group_code(CorporateCourseSelectionPage.GroupCODES.get(1));
				}
		

				@When("User clicks on the Save Changes button in the group code section")
				public void user_clicks_on_save_changes_button_in_group_code_section() {
				    dashboardPage.click_save_changes_group_code();
				}
		
				@Then("User clicks on the OK button for code alert")
				public void user_clicks_on_ok_button_for_code_alert() {
					dashboardPage.verify_group_code_update();
				}
				
				@When("User clicks on the dashboard from the main menu")
				public void user_clicks_on_the_dashboard_from_the_main_menu() {
					dashboardPage.enrolledCourse_viaGroupCode();
				}
				
				  @Then("User should see the enrolled course")
				    public void user_should_see_the_enrolled_course() {
				        dashboardPage.verifyEnrolledCourse();
				    }
		
				@When("User clicks view course button")
				public void user_clicks_view_course_button() {
					dashboardPage.viewCoursePurchaseViaGroupCode();
				}
				 @Then("User should see the Course Chapter")
				    public void user_should_see_the_course_chapter() {
					 dashboardPage.viewCourseChapter();
				    }
				
				
				@Then("User clicks all chapters of the course menu title and able to see content of the course")
				public void user_clicks_all_chapters_of_the_course_menu_title_and_able_to_see_content_of_the_course() throws InterruptedException {
					dashboardPage.courseContentsViaGroupCode();
				}
				
				@Then("User redirected to Dashboard page and sees Download Certificate option")
				public void user_redirected_to_dashboard_page_and_sees_download_certificate_option() throws InterruptedException {
				    dashboardPage.verify_downloadCertificate_option();
				    
				}		
		
		
				@Then("User should be logged out and redirected to the Home page")
				public void user_should_be_logged_out_and_redirected_to_the_home_page() throws InterruptedException {
					loginPage.home_page_validation();	
				}
		
		
				@When("User clicks on the Logout button from the main menu")
				public void user_clicks_on_the_logout_button_from_the_main_menu() {
					loginPage.click_logout();
				}
		
		
				@When("User clicks on the Register Here link")
				public void user_clicks_on_the_register_here_link() {
					loginPage.click_register();
				}
			
				@Then("User should be redirected to the registration page")
				public void user_should_be_redirected_to_the_registration_page() {
					registrationPage.Registration_page_validation();
				}
				@When("User enter the Username\\/Email as {string}")
				public void user_enter_the_username_email_as(String username) {
					resetpasswordPage.enter_username(username);
				}
		
		
				@Then("User lands on the Learntastic Page")
				public void user_lands_on_the_Learntastic_page() {
					dashboardPage.verify_learntasticPage();
				}
		
				@Then("User lands on the Cart Page")
				public void user_lands_on_the_cart() throws InterruptedException {
					courseSelectionPage.verify_cartPageDisplays();
				}
		
		
				@Then("User should be navigated to the Single Course page")
				public void user_should_be_navigated_to_the_single_course_page() throws InterruptedException {
					dashboardPage.single_course_tab();
				}
		
				@When("User attends the first 12 questions")
				public void userAttendsFirst12Questions() throws InterruptedException {

					quizpage.answerQuestions(12); // Answer first 12 questions
				}
		
		
				@When("User select {string}")
				public void user_select(String page) {
					fieldOfStudyPage.select_healthcareprovider(page);
				}
		
		
				@Then("User lands on Registration Page")
				public void user_lands_on_register_page() throws InterruptedException {
					registrationPage.verifyregistrationPageDisplays();
				}
			
				@When("User enters the following valid register details:")
				public void userEntersRegistrationDetails(DataTable dataTable) throws InterruptedException {
					Map<String, String> data = dataTable.asMap(String.class, String.class);
			
					String firstName = data.get("First Name");
					String lastName = data.get("Last Name");
					String phoneNumber = data.get("Phone Number");
					String emailAddress = data.get("Email Address");
					String username = data.get("Username");
					String password = data.get("Password");
					String confirmPassword = data.get("Confirm Password");
					quizpage.quiz_register(firstName, lastName, phoneNumber, emailAddress, username, password, confirmPassword);
			
				}
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//	@Given("User is on the registration page")
//	public void user_is_on_the_registration_page() {
//		registrationPage.Registration_page_validation();
//	}
//	
//	@When("User clicks on the Start Now button")
//	public void user_startnow_button() {
//
//		dashboardPage.click_startnow_button();
//	}
//
//
//	@Then("User should redirected to the dashboard page")
//	public void user_should_redirected_to_the_dashboard_page() throws InterruptedException {
//		dashboardPage.verifyDashboardPageDisplays();
//	}
//
//	@Then("User should see an error message above the Username input box stating {string}")
//	public void user_should_see_an_error_message_above_the_username_input_box_stating(String error)
//			throws InterruptedException {
//
//		registrationPage.error_validation(error);
//	}
//

//
//	@Given("User is on the login page")
//	public void user_is_on_the_login_page() {
//		loginPage.login_page_validation();
//	}
//

//
//	// logout
//	
//
//	
//	
//
//
//	@When("User enters the following valid registration details with Group Code:")
//	public void user_enters_the_following_valid_registration_details_groupcode(DataTable dataTable)
//			throws InterruptedException {
//
//		Map<String, String> data = dataTable.asMap(String.class, String.class);
//
//		String firstName = data.get("First Name");
//		String lastName = data.get("Last Name");
//		String phoneNumber = data.get("Phone Number");
//		String emailAddress = data.get("Email Address");
//		String username = data.get("Username");
//		String password = data.get("Password");
//		String confirmPassword = data.get("Confirm Password");
//		String GroupCode = data.get("Group Code");
//		registrationPage.enter_registration_detail_with_code(firstName, lastName, phoneNumber, emailAddress, username,
//				password, confirmPassword, GroupCode);
//
//	}
//
//	
//	@Then("User should see an existing account error message")
//	public void user_should_see_existing_account_an_error_message() {
//
//		registrationPage.error_validation_existing_account();
//	}
//

//
//	
//	 
//

//	
//	
//
//	@When("User selects the course as {string}")
//	public void user_selects_the_course_as(String course) {
//		courseSelectionPage.select_course(course);
//	}
//
//
//	
//	
//	
//	@When("User selects the first available time slot for the selected date")
//	public void select_first_available_date() {
//		billingPage.selecttime();
//	} 
//
//
//	@When("User selects the Card type as {string}")
//	public void user_select_cardtype(String card) {
//		billingPage.selectcardtype(card);
//
//	}
//	
//	@Then("User lands on the Course Page")
//	public void user_lands_on_the() throws InterruptedException {
//		courseSelectionPage.verify_coursePageDisplays();
//	}
//	
//	
//	
//	

//	
//	
//	
//	@Then("User lands on the Hands-on Kit Page")
//	public void user_lands_on_handson_kirpage() throws InterruptedException {
//		billingPage.verify_handsonkit_PageDisplays();
//	}
//	
//	
//	
//	
//
//	@Then("User should see the coupon applied message as {string}")
//	public void user_lands_on_the_coupon(String coupon) throws InterruptedException {
//		paymentPage.verify_couponappliedDisplays(coupon);
//	}
//
//	@Then("User lands on the Quiz Page")
//	public void user_lands_on_the_() throws InterruptedException {
//		quizpage.verify_quizPageDisplays();
//	}
//
//

//
//
//
//
//	@When("User attends all the questions")
//	public void user_attends_all_questions() throws InterruptedException {
//		quizpage.question__answer();
//	}
//
//
//
//	@When("User taps on Continue to Download Card")
//	public void user_taps_on_download_card() throws InterruptedException {
//		paymentPage.select_download_card();
//
//	}
//
//
//	
//
//	@When("User taps on the I Accept button")
//	public void user_taps_on_the_I_accept_button() throws InterruptedException {
//		dashboardPage.click_i_accept_button();
//	}
//	
//	@When("User Search {string} from the search bar")
//	public void user_taps_on_the__search_button(String course) throws InterruptedException {
//		courseSelectionPage.coursesearch(course);
//	}
//	@When("User taps on the Add To Cart button")
//	public void user_taps_on_the_addcart_button() throws InterruptedException {
//		courseSelectionPage.searchbutton();
//	}
//	@When("User Select the {string}")
//	public void selectcourse_button(String course) throws InterruptedException {
//		courseSelectionPage.coursesearch(course);
//	}
//
//

//
//	@When("User taps on the Store tab")
//	public void user_taps_on_the_store_button() throws InterruptedException {
//		dashboardPage.click_store_button();
//	}
//
//
//
//	@Then("User lands on Purchased courses list Page")
//	public void user_lands_on_the_purchasecourse_page() {
//		dashboardPage.verifypurchasecoursePageDisplays();
//	}
//	
//	
//
//	@When("User select the category in the popup")
//	public void user_select_the_category_in_the_popup() {
//	  dashboardPage.popupSelect("Pharmacist");
//	}
//
//	@When("Click on Save button")
//	public void click_on_save_button() {
//	  dashboardPage.clickSaveButton();
//	}
//
//	@Then("User lands on Store list Page")
//	public void user_lands_on_the_store_page() {
//		dashboardPage.verifystorePageDisplays();
//	}
//
//	@When("User Selects the Course as {string}")
//	public void user_selects_the_course(String courseName) {
//		courseSelectionPage.ce_certificate(courseName);
//	}
//
//
//	@When("User enters the quantity as {string}")
//	public void user_enters_the_quantity(String quantity) {
//		courseSelectionPage.ce_certificate_quantity(quantity);
//	}
//
//	@When("User tap on Add to Card button")
//	public void user_tap_on_add_to_cart_button() {
//		
//		
//		courseSelectionPage.ce_certificate_addtocart();
//	}
//
//
//
//	
//

//

//	
//	@When("User tap on Proceed to Checkout button")
//	public void user_tap_on_proceed_to_checkout_button() {
//		dashboardPage.Proceed_to_Checkout();
//	}
//
//
//	@When("User selects the course as {string} under {string}")
//	public void user_selects_the_course(String courseName, String productTitle) {
//		courseSelectionPage.selectCourseByProduct(productTitle, courseName);
//	}
//
//	@When("User clicks on the View Cart Content button")
//	public void user_clicksontheViewCartontentbutton() {
//		registrationPage.click_ViewCartContent_button();
//	}
//	
//
//	@Then("User should not see the message: {string}")
//	public void user_should_see_listed_page(String msg) {
//		dashboardPage.verify_cart(msg);
//	}
//	   
//
//
//	@When("User enters the quantity as {string} for {string}")
//	public void user_enters_the_quantity(String quantity, String productTitle) {
//		courseSelectionPage.selectQuantityByProduct(productTitle, quantity);
//	}
//
//	@When("User clicks on Add to cart for {string}")
//	public void user_clicks_add_to_cart(String productTitle) {
//		courseSelectionPage.clickAddToCartByProduct(productTitle);
//		courseSelectionPage.close_button();
//		
//	}
//	
	



}
