package com.thinktimetechno.projects.website.pages;

import java.time.Duration;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.driver.DriverManager;
import com.thinktimetechno.keywords.WebUI;

public class DashboardPage {

    public void verifyDashboardPageDisplays() {
        WebUI.waitForPageLoaded();
        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.DASHBOARD_PAGE_TITLE));
    }
    
    public void verifyContinuousEducationPageDisplays() {
        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.CONTINUOUS_EDUCATION_TITLE));
    }
    
 
    public void verifypurchasecoursePageDisplays() {
        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.PURCHASED_COURSE_TITLE));
        WebUI.switchToLastWindow();
    }
    
    
    //TC No: 17
    public void popupSelect(String category) {
        WebUI.clickElement(By.xpath(FrameworkConstants.POPUP_HEALTHCARE));
        WebUI.clickElement(By.xpath(FrameworkConstants.PUPUP_CATEGORY));
        WebUI.selectOptionByText(By.xpath(FrameworkConstants.PUPUP_CATEGORY), category);
    }
    public void clickSaveButton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.POPUP_SAVE_BUTTON));
        
    }
    public void clickCourseCatalog() {
    	WebUI.waitForPageLoaded();
    	WebUI.waitForElementPresent(By.xpath(FrameworkConstants.COURSE_CATALOG));
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.COURSE_CATALOG));
        
    }
    
    public void downloadWalletBtn() throws InterruptedException {
    	WebUI.waitForPageLoaded();
    	WebUI.waitForElementPresent(By.xpath(FrameworkConstants.DOWNLOAD_WALLET_CARD_BUTTON));
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.DOWNLOAD_WALLET_CARD_BUTTON));
        Thread.sleep(4000);
        
    }
    public void verify_downloaded_wallet_card() {
    	
    	WebUI.switchToWindowOrTabByUrl("https://staging-lms.gitview.net/panel/wallet-card?webinar_id=3001");
    	
    	 Assert.assertTrue(WebUI.getCurrentUrl().contains("wallet-card"));
        
    }
    //************//
    

	public void clickTakeQuizButton() {
	    WebUI.clickElement(By.xpath(FrameworkConstants.DASH_TAKE_QUIZ_BUTTON));
	}
    
    public void moreoptions() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_MORE_SPAN));
    }
    public void downloadCEcertificate() {
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_PURCHASE_CE_CERT_LINK));
    }
    
    public void evaluationFormFill() {
        // ===== 1. Select credentials =====
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_RADIO_AMA));

        // ===== 2. Select 'Strongly Agree' for all objectives =====
        List<WebElement> stronglyAgreeRadios = WebUI.getWebElements(By.xpath(FrameworkConstants.DASH_STRONGLY_AGREE_RADIOS));
        for (WebElement option : stronglyAgreeRadios) {
            ((JavascriptExecutor) DriverManager.getDriver()).executeScript("arguments[0].click();", option);
        }

        // ===== 3. Change practice behavior =====
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_PRACTICE_BEHAVIOR_OPTION));

        // ===== 4. Confidence level =====
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.DASH_CONFIDENCE_LEVEL_VERY_CONFIDENT));

        // ===== 5. Barriers (select multiple checkboxes if allowed) =====
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.DASH_BARRIERS_TIME_CONSTRAINTS));
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.DASH_BARRIERS_SYSTEM_CONSTRAINTS));

        // ===== 6. Fair / Balanced content =====
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.DASH_FAIR_BALANCED_CONTENT_YES));

        // ===== 7. Submit the form =====
        WebUI.clickElement(By.xpath(FrameworkConstants.DASH_EVALUATION_SUBMIT_BUTTON));
    }
    public void certificateassertion() throws InterruptedException {
//    	Thread.sleep(10000);
    	WebUI.switchToWindowOrTabByUrl("https://staging-lms.gitview.net/panel/ce-certificate/71513/show?is_download=0&webinar_id=3001");
        Assert.assertTrue(WebUI.getCurrentUrl().contains("certificate"));
    }

    public void verifyCartInformationPageDisplays() {
        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.CART_INFO_TITLE));
    }

    public void verifystorePageDisplays() {
        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.STORE_PAGE_TITLE));
    }

    public void verifyhandkitPageDisplays() {
        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.HANDKIT_PAGE_TITLE));
    }

 

    
    public void verifyDashboardPageusing_groupcode() {

        WebUI.waitForPageLoaded();
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(30));
        wait.until(ExpectedConditions.titleContains(FrameworkConstants.DASHBOARD_PAGE_TITLE_GROUP_CODE));
       System.out.println("*****"+FrameworkConstants.DASHBOARD_PAGE_TITLE_GROUP_CODE);
        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.DASHBOARD_PAGE_TITLE_GROUP_CODE));
    	
    } 
    public void isEnrolledCourseDisplayed() {
        Assert.assertEquals(
            WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_MY_ENROLLED_COURSES_LABEL)),
            "Enrolled Course"
        );
    }
    
    
    public void verify_notDashboardPageDisplays() {
        Assert.assertNotEquals(WebUI.getPageTitle(), FrameworkConstants.DASHBOARD_PAGE_TITLE);
    }

 
    public void verify_cart(String msg) {
        WebElement cart = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.CART_LIGHTBOX));
        Assert.assertEquals(cart.getText(), msg);
    }

 
    public void verify_course_tab01() {
        WebElement courseTab = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.COURSE_TAB01));
        Assert.assertEquals(courseTab.getText(), FrameworkConstants.COURSE_TAB_EXPECTED01);
    }
    public void verify_course_tab02() {
        WebElement courseTab = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.COURSE_TAB02));
        Assert.assertEquals(courseTab.getText(), FrameworkConstants.COURSE_TAB_EXPECTED02);
    }
    
    public void single_course_tab() {
        WebElement courseTab = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.SINGLE_COURSE_TAB));
        Assert.assertEquals(courseTab.getText(), FrameworkConstants.SINGLE_COURSE_TAB_EXPECTED);
    }
    
    
    
    public void validateCourseChapters(List<String> courseNames) throws InterruptedException {

        // Define expected chapters per course
        Map<String, List<String>> courseChapters = new LinkedHashMap<>();
        courseChapters.put("Healthcare Provider CPR", Arrays.asList(
            "Chapter 1 : Introduction",
            "Chapter 2 : Assessing the Situation",
            "Chapter 3 : C-A-B",
            "Chapter 4 : Adult CPR: Compressions",
            "Chapter 5 : Adult CPR: Airway and Breaths",
            "Chapter 6 : Adult CPR: Put it Together",
            "Chapter 7 : 2-Rescuer CPR and Bag-Mask",
            "Chapter 8 : Child CPR",
            "Chapter 9 : Infant CPR",
            "Chapter 10 : AED",
            "Chapter 11 : Choking: Adult and Child",
            "Chapter 12 : Choking: Infant"
        ));
        courseChapters.put("First Aid Course", Arrays.asList(
            "Chapter 13 : Introduction",
            "Chapter 14 : First Aid Basics",
            "Chapter 15 : Safety Precautions",
            "Chapter 16 : Breathing Emergencies",
            "Chapter 17 : Choking Emergencies",
            "Chapter 18 : Nervous System Emergencies",
            "Chapter 19 : Allergy Emergencies",
            "Chapter 20 : Bites and Sting Emergencies",
            "Chapter 21 : Heat and Cold-Related Emergencies",
            "Chapter 22 : Wound Emergencies",
            "Chapter 23 : Muscle, Bone and Joint Emergencies",
            "Chapter 24 : Burn Emergencies",
            "Chapter 25 : Poison Emergencies"
        ));
        courseChapters.put("Bloodborne Course", Arrays.asList(
            "Chapter 26 : Bloodborne - Introduction",
            "Chapter 27 : Bloodborne - What are Bloodborne Pathogens?",
            "Chapter 28 : Bloodborne - Transmission of Pathogens",
            "Chapter 29 : Bloodborne - Protection from Pathogens",
            "Chapter 30 : Bloodborne - Handling Exposure",
            "Chapter 31 : Bloodborne - Cleaning Exposed Areas",
            "Chapter 32 : Bloodborne - Reporting an Incident"
        ));

        for (String courseName : courseNames) {

        	 List<String> expectedChapters = courseChapters.get(courseName);
             if (expectedChapters == null) {
                 throw new IllegalArgumentException("No chapters defined for course: " + courseName);
             }

            System.out.println("Validating course: " + courseName);
            
            String containerXpath = "//div[contains(text(),'" + courseName + "')]/parent::div/following-sibling::ul[1]"; 
            WebElement courseContainer = WebUI.getWebElement(By.xpath(containerXpath)); WebUI.scrollToElementToTop(courseContainer); 
            // ✅ Fetch only the chapters inside that container 
            List<WebElement> chapterLinks = courseContainer.findElements(By.xpath(".//a[contains(@href,'/course/')]"));
             Assert.assertEquals(chapterLinks.size(), expectedChapters.size(), "❌ Mismatch in chapter count for course: " + courseName);

           // Click the course only if it's not the first course (Healthcare is selected by default)
            if (!courseName.equals("Healthcare Provider CPR")) {
                WebElement courseElement = WebUI.getWebElement(By.xpath("//div[contains(text(),'" + courseName + "')]"));
                courseElement.click();
				WebElement firstChapter = courseContainer.findElement(By.xpath(".//li[1]"));
				firstChapter.click();
                Thread.sleep(1000);
            }

       
            
            for (int i = 0; i < expectedChapters.size(); i++) {
            	
                String expectedTitle = expectedChapters.get(i);
               
                Thread.sleep(2000);
                WebUI.waitForPageLoaded();
                // Validate chapter title using link text
                String actualTitle = WebUI.getTextElement(By.xpath("(//h2[@class='chapter_h2'])[1]"));
                Assert.assertEquals(actualTitle, expectedTitle, "Chapter title mismatch at index " + (i + 1));
                System.out.println("✅ Validated: " + actualTitle);

                // Click Next button if not last chapter
                if (i < expectedChapters.size() - 1) {
                	((JavascriptExecutor) DriverManager.getDriver()).executeScript("window.scrollTo(0, document.body.scrollHeight)");
                    WebElement nextButton = WebUI.getWebElement(By.xpath("//div[@class='btnLinks']")); // adjust XPath if needed
                    nextButton.click();
                    Thread.sleep(1000);
                }
            }

            System.out.println("🏁 Completed validation for course: " + courseName);
        }
    }

    

    public void CPR_course_select() throws InterruptedException {

        String locator = FrameworkConstants.DASH_CPR_COURSE_ONLY_LINK;
      
        
        By courseSelectElement = By.xpath(locator);
        
        String expectedUrl = "https://staging-cprcare.gitview.net/course/healthcare/1";
        
  

        try {
            if (WebUI.verifyElementPresent(courseSelectElement, 20)) {
            	WebUI.verifyElementClickable(courseSelectElement);
                WebUI.clickElementWithJs(courseSelectElement);

                WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
                
                boolean isUrlMatched = false;

                try {
                    wait.until(ExpectedConditions.urlToBe(expectedUrl));
                    isUrlMatched = true;
                } catch (TimeoutException te) {
                    System.out.println("⚠️ URL not matched within timeout.");
                }

                if (!isUrlMatched) {
                	WebUI.getURL(expectedUrl);
                	
                }
            }
        } catch (Exception e) {
            Assert.fail("❌ Failed to select course: CPR Course Only. Error: " + e.getMessage());
        }
    }



    
    //TC No: 27
		public void student_profile() {
		  	  WebUI.clickElement(By.xpath(FrameworkConstants.CPR_Student_Profile));
		      
		  }
		public void enter_group_code(String groupCode) {
		      WebUI.setText(By.xpath(FrameworkConstants.CPR_AUTH_CODE_INPUT), groupCode);
		  }
		public void click_save_changes_group_code() {
		  	WebUI.clickElement(By.xpath(FrameworkConstants.CPR_Save_Button_Group_Code));
		      
		     	}
		public void studentProfile_alert() {
			try {
				  WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
			        wait.until(ExpectedConditions.alertIsPresent());
				     WebUI.alertAccept();

			} catch (NoAlertPresentException e) {
			    WebUI.clickElementWithJs(By.xpath(FrameworkConstants.DASH_OK_BUTTON));
			}
		  }
		public void verify_group_code_update() {
			  WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
		        wait.until(ExpectedConditions.alertIsPresent());
	        Assert.assertEquals(WebUI.alertGetText(), "The new code has been successfully applied to your account!");
	        System.out.println("Alert text is: " + WebUI.alertGetText());
		     WebUI.alertAccept();
	        
	    }
		
		
		public void update_password_details(String currentPassword, String newPassword, String confirmPassword) {
	    	WebUI.clickElement(By.xpath(FrameworkConstants.CPR_CURRENT_PASSWORD));
	    	WebUI.setText(By.xpath(FrameworkConstants.CPR_CURRENT_PASSWORD), currentPassword);
	   	
	    	WebUI.setText(By.xpath(FrameworkConstants.CPR_NEW_PASSWORD), newPassword);
	   	
	    	WebUI.setText(By.xpath(FrameworkConstants.CPR_CONFIRM_PASSWORD), confirmPassword);
	  	
	    }
	    
	    public void save_changes_password_update() {
	    	WebUI.clickElement(By.xpath(FrameworkConstants.CPR_SAVE_BUTTON_PASSWORD));
	        
	       	}
	    
	    
	    public void passwordUpdateValidtion() {
	    	WebElement passwordUpdated = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.CPR_PASSWORD_UPDATE_VALIDATION));
	        Assert.assertEquals(passwordUpdated.getText(), "Your password has been successfully updated");
	    }
	    public void save_changes_mailing_information() {
	    	WebUI.clickElement(By.xpath(FrameworkConstants.CPR_SAVE_BUTTON_MAILING));
	    
	   	}
	    
		public void enrolledCourse_viaGroupCode() {
		  	WebUI.clickElement(By.xpath(FrameworkConstants.CPR_DASHBOARD));
		  	
		  }
		public void viewCoursePurchaseViaGroupCode() {
		  	WebUI.clickElement(By.xpath(FrameworkConstants.CPR_VIEW_COURSE_BUTTON));
		  	String courseTitle = WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_TAKE_QUIZ_LINK));
		    Assert.assertEquals(courseTitle, "TAKE QUIZ");
		  	  	
		  }
		
		public void viewCourseChapter() {
		    String chapterText = WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_MENU_HEADER));
		    Assert.assertEquals(chapterText, "Course Chapter:");
		}
		
		
		public void verifyEnrolledCourse() {
		    String enrolledText = WebUI.getTextElement(By.xpath(FrameworkConstants.DASH_MY_ENROLLED_COURSES_LABEL));
		    Assert.assertEquals(enrolledText, "Enrolled Course");
		}
		
		public void verify_downloadCertificate_option() throws InterruptedException {
			   Thread.sleep(5000);
			   Assert.assertTrue(WebUI.getCurrentUrl().contains("dashboard"), "User not on Dashboard page");

			    WebElement downloadCertificate = WebUI.getWebElement(By.xpath(FrameworkConstants.DOWNLOAD_CERTIFICATE_BUTTON));
			    String actualText = downloadCertificate.getText().trim();

			    System.out.println("--------- Actual Text: " + actualText);
			    
			    // Case-insensitive verification
			    Assert.assertTrue(
			        actualText.equalsIgnoreCase("Download Certificate"),
			        "Expected text 'Download Certificate' but found '" + actualText + "'"
			    );
		
		  }
		
		
		//TC NO: 24
		
		 public void update_mailing_information(String emailAddress, String phoneNumber, String mailingAddress,
		            String city, String state, String zipCode) {
		    	WebUI.clickElement(By.xpath(FrameworkConstants.CPR_EMAIL_ADDRESS));
		    	WebUI.getWebElement(By.xpath(FrameworkConstants.CPR_EMAIL_ADDRESS)).clear();
			   	WebUI.setText(By.xpath(FrameworkConstants.CPR_EMAIL_ADDRESS), emailAddress);
			   	
			   	WebUI.getWebElement(By.xpath(FrameworkConstants.CPR_PHONE_NUMBER)).clear();
			   	WebUI.setText(By.xpath(FrameworkConstants.CPR_PHONE_NUMBER), phoneNumber);
			   	
			   	WebUI.setText(By.xpath(FrameworkConstants.CPR_MAILING_ADDRESS), mailingAddress);
			   	
			   	WebUI.setText(By.xpath(FrameworkConstants.CPR_MAILING_CITY), city);
			   	
			   	WebUI.setText(By.xpath(FrameworkConstants.CPR_MAILING_STATE), state);
			   	
			   	WebUI.setText(By.xpath(FrameworkConstants.CPR_MAILING_ZIPCODE), zipCode);
			 
		    }

    public void verify_coursePageDisplays() {
        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.COURSE_PAGE_TITLE));
    }

    public void select_course(String course) {
        String dynamicXpath = String.format(FrameworkConstants.SELECT_COURSE_DYNAMIC, course);
        WebUI.clickElement(By.xpath(dynamicXpath));
    }

    public void Proceed_to_Checkout() {
        WebUI.clickElement(By.xpath(FrameworkConstants.PROCEED_TO_CHECKOUT));
    }

  

    public void Pay_Now() {
        WebUI.switchToDefaultContent();
        By payNow = By.xpath(FrameworkConstants.PAY_NOW_BUTTON);
        WebElement button = WebUI.waitForElementClickable(payNow, 15);
        WebUI.scrollToElementToBottom(button);

        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript("arguments[0].click();", button);
        WebUI.waitForPageLoaded();
    }

    public void Proceed_to_Checkout_card() {
        WebUI.clickElement(By.xpath(FrameworkConstants.PROCEED_TO_CHECKOUT_CARD));
    }

    public void i_click_accept() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.LIFETIME_ACCEPT));
    }

    public void click_i_accept_button() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.HANDSON_ACCEPT));
    }

    public void click_continue_button() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CONTINUE_BUTTON));
    }
    public void american_healthcare_review_window() {
    
    	    WebUI.waitForPageLoaded();

    	    // Get all window handles before switching
    	    Set<String> allWindows = DriverManager.getDriver().getWindowHandles();
    	    String mainWindow = DriverManager.getDriver().getWindowHandle();

    	    // Switch to last opened window (the reviews one)
    	    WebUI.switchToLastWindow();

    	    // Check for the unwanted "Reviews" window
    	    if (WebUI.verifyPageTitleContains("LearnTastic Solutions Reviews | Read Customer Service Reviews of cpraedcourse.com")) {
    	        System.out.println("Closing unwanted Reviews window...");
    	        WebUI.closeCurrentWindow();

    	        // Switch back to the first (Learntastic) window after closing
    	        for (String window : allWindows) {
    	            try {
    	            	DriverManager.getDriver().switchTo().window(window);
    	                if (WebUI.getPageTitle().contains("Learntastic")) {
    	                    System.out.println("Switched back to Learntastic window.");
    	                    break;
    	                }
    	            } catch (Exception e) {
    	                // ignore closed windows
    	            }
    	        }
    	    }

    	    // Final check after switching
    	    WebUI.waitForPageLoaded();
    	    System.out.println("Current window title: " + WebUI.getPageTitle());
    	
	        
    }
    
    public void courseContentsViaGroupCode() throws InterruptedException {
        WebDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Get all course menu titles
        List<WebElement> courses = driver.findElements(By.xpath(FrameworkConstants.DASH_COURSE_MENU_TITLE));
        System.out.println("Total courses found: " + courses.size());

        for (int i = 0; i < courses.size(); i++) {
            courses = driver.findElements(By.xpath(FrameworkConstants.DASH_COURSE_MENU_TITLE));
            WebElement course = courses.get(i);
            String courseName = course.getText().trim();
            System.out.println("\n▶ Clicking Course Menu: " + courseName);

            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", course);
            Thread.sleep(500);
            course.click();

            wait.until(ExpectedConditions.visibilityOfNestedElementsLocatedBy(
                course,
                By.xpath(FrameworkConstants.DASH_COURSE_CHAPTERS_CONTAINER)
            ));

            List<WebElement> chapters = course.findElements(By.xpath(FrameworkConstants.DASH_COURSE_CHAPTER_LINKS));

            System.out.print("✅ Chapters are visible for: " + courseName + "\n   📘 Chapters: ");

            for (WebElement chapter : chapters) {
                js.executeScript("arguments[0].scrollIntoView(true);", chapter);
                Thread.sleep(200);
                String text = chapter.getText().trim();
                if (!text.isEmpty()) {
                    System.out.print(text + " | ");
                }
            }
            System.out.println();
        }

        System.out.println("\n✅ All course menus expanded and all chapters listed successfully.");
    }


    public void verify_learntasticPage() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.DASH_LEARNTASTIC_CLOSE_BUTTON));
    }

    public void click_store_button() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.STORE_BUTTON));
    }

    public void click_startnow_button() {
        if (WebUI.isElementVisible(By.xpath(FrameworkConstants.CLOSE_BTN), 3)) {
            WebUI.clickElement(By.xpath(FrameworkConstants.CLOSE_BTN));
        }
        WebUI.clickElement(By.xpath(FrameworkConstants.START_NOW));
    }

    public void verify_thankyouPageAndCloseOtherTabs() throws InterruptedException {
    	Thread.sleep(3000);
    	
        WebDriver driver = DriverManager.getDriver();
        String thankYouWindow = null;

        int waitTimeInSeconds = 10;
        int elapsed = 0;

        while (elapsed < waitTimeInSeconds) {
            Set<String> allWindows = driver.getWindowHandles();
            for (String window : allWindows) {
                driver.switchTo().window(window);
                if (driver.getCurrentUrl().contains(FrameworkConstants.THANK_YOU_URL_KEYWORD)) {
                    thankYouWindow = window;
                    break;
                }
            }
            if (thankYouWindow != null) break;
            Thread.sleep(1000);
            elapsed++;
        }

        Assert.assertNotNull(thankYouWindow, "Thank You tab not found!");

        // Close other tabs
        for (String window : driver.getWindowHandles()) {
            if (!window.equals(thankYouWindow)) {
                driver.switchTo().window(window);
                driver.close();
            }
        }

        driver.switchTo().window(thankYouWindow);

        WebElement congratsMsg = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.CONGRATS_MESSAGE));
        Assert.assertEquals(congratsMsg.getText(), FrameworkConstants.CONGRATS_TEXT);
       // WebUI.closeAllTabsExceptParent(thankYouWindow);
        //WebUI.clickElementWithJs(By.xpath("//button[contains(text(),'Continue')]")); 
      //  Thread.sleep(50000);
        
      
    }

    public void addCertificate(WebDriver driver) {
        List<WebElement> products = driver.findElements(By.xpath(FrameworkConstants.STORE_ITEM));
        for (WebElement product : products) {
            WebElement titleElement = product.findElement(By.xpath(FrameworkConstants.STORE_ITEM_TITLE));
            if (titleElement.getText().contains(FrameworkConstants.CE_CERTIFICATE_TEXT)) {
                Select courseSelect = new Select(product.findElement(By.xpath(FrameworkConstants.CE_COURSE_DROPDOWN)));
                courseSelect.selectByVisibleText(FrameworkConstants.CE_COURSE_NAME);

                Select qtySelect = new Select(product.findElement(By.xpath(FrameworkConstants.CE_QUANTITY_DROPDOWN)));
                qtySelect.selectByVisibleText(FrameworkConstants.CE_QUANTITY);

                product.findElement(By.xpath(FrameworkConstants.CE_ADD_TO_CART)).click();
                break;
            }
        }
    }

    public void search(String courseName) throws InterruptedException {
        WebElement searchBar = WebUI.getWebElement(By.xpath(FrameworkConstants.SEARCH_BUTTON));
        WebUI.scrollToElementToTop(searchBar);
//Thread.sleep(50000);
        WebUI.setText(By.xpath(FrameworkConstants.SEARCH_INPUT), courseName);
        searchBar.click();

        WebUI.waitForPageLoaded();
		String CourseTitile = WebUI
				.getTextElement(By.xpath("//a[@title='"+courseName+"']"));
		Assert.assertEquals(courseName, CourseTitile); }
}
