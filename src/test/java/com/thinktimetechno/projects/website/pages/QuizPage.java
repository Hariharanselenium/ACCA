package com.thinktimetechno.projects.website.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.driver.DriverManager;
import com.thinktimetechno.keywords.WebUI;

public class QuizPage {

	public void click_quiz_button() {
		WebUI.clickElement(By.xpath(FrameworkConstants.QUIZ_TAKE_BUTTON));
	}

	public void click_reattemptquiz_button() throws InterruptedException {
	//Thread.sleep(500000);
		WebUI.clickElement(By.xpath(FrameworkConstants.QUIZ_REATTEMPT_BUTTON));
	}

	public void verify_quizPageDisplays() {
		Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.QUIZ_PAGE_TITLE));

	}
	public void verify_quiz1PageDisplays() {
		Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.QUIZ_PAGE_TITLE1));

	}
	
	public void verify_quiz2PageDisplays() {
		Assert.assertTrue(WebUI.verifyPageTitleContains("Takequiz | Express - American CPR Care Association"));

	}


	public void verify_quiz_PageDisplays(String coursename) {
		  String expectedTitle = "";

		    switch (coursename.toLowerCase()) {
		        case "both - cpr & first aid course":
		            expectedTitle = FrameworkConstants.QUIZ_CPR_FIRSTAID_PAGE_TITLE;
		            break;
		        case "all course combo":
		            expectedTitle = FrameworkConstants.QUIZ_ALL_COURSE_COMBO_PAGE_TITLE;
		            break;
		        case "cpr course only":
		            expectedTitle = FrameworkConstants.QUIZ_SINGLE_COURSE_PAGE_TITLE;
		            break;
		        case "cpr course":
		            expectedTitle = FrameworkConstants.QUIZ_CPR_COURSE_PAGE_TITLE;
	                break;
		        default:
		            Assert.fail("Invalid course type provided: " + coursename);
		    }

		    Assert.assertTrue(
		        WebUI.verifyPageTitleContains(expectedTitle),
		        "Expected quiz page title not found for: " + coursename
		    );

	}

	public void verify_successquizDisplays(String msg) {

		WebElement successquiz = WebUI.waitForElementVisible(By.xpath(
				FrameworkConstants.QUIZ_SUCCESS_MESSAGE));
		String successquiztext = successquiz.getText();

		Assert.assertEquals(successquiztext, msg);
	}

	public void verify_failedquizDisplays(String msg) {

		WebElement successquiz = WebUI.waitForElementVisible(By.xpath(
				FrameworkConstants.QUIZ_FAILED_HEADER));
		String successquiztext = successquiz.getText();

		Assert.assertEquals(successquiztext, msg);
	}

	public void verify_successquizPageDisplays() {

		WebElement successquiz = WebUI
				.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_PASS_HEADER));
		String successquiztext = successquiz.getText();

		Assert.assertEquals(successquiztext, FrameworkConstants.QUIZ_CONGRATS_TEXT);
	}
	

	public void verify_quizsuccessPageDisplays() throws InterruptedException {
	//	Thread.sleep(500000);
		WebElement successquiz = WebUI
				.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_CONGRATS_HEADER));
		String successquiztext = successquiz.getText();
		Assert.assertTrue(successquiztext.contains(FrameworkConstants.QUIZ_CONGRATS_TEXT));
//		Assert.assertEquals(successquiztext, FrameworkConstants.QUIZ_CONGRATS_TEXT);
	}
	public void verify_failedquizPageDisplays() throws InterruptedException {
//Thread.sleep(500000);
	//	WebUI.waitForPageLoaded();
//Sorry! You did not reach a passing score of 75% or higher. You may re-attempt the quiz at no additional charge.
		WebElement successquiz = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_FAILED_HEADER));
		String successquiztext = successquiz.getText();
//System.out.println("successquiztext"+successquiztext);
		Assert.assertEquals(successquiztext, FrameworkConstants.QUIZ_FAILED_HEADER_TEXT);
	}

	public void question__answer() throws InterruptedException {
		List<WebElement> questions = WebUI.getWebElements(By.xpath(FrameworkConstants.QUIZ_QUESTION_LIST));
		int i = 0;

		for (WebElement question : questions) {
			String questionText = question.getText().trim();
			String cleanText = questionText.split("\\) ")[1];
			String correctAnswer = getwrongAnswer(cleanText); // This should return something like "D. Both B and C"

			if (!correctAnswer.isEmpty()) {
				// Corrected XPath to locate <input> preceding the matching <label>
				By answerLocator = By.xpath("//label[text()='" + correctAnswer
						+ "']/preceding-sibling::input[@class='input-radio-answer']");
				WebUI.clickElementWithJs(answerLocator);
				i++;
			}

			// Click "Next" every 4 answers
			if (i % 4 == 0 && i < 20) {
				WebElement nextButton = WebUI.getWebElement(By.xpath(FrameworkConstants.QUIZ_NEXT_BUTTON));
				if (nextButton.isDisplayed()) {
					WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_NEXT_BUTTON));
				}
			}
		}
	}

	public void answer_all_questions(String courseType, int totalQuestions) throws InterruptedException {
		
		
		WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_LIST), 10);
		
		
	    List<WebElement> questions = WebUI.getWebElements(By.xpath(FrameworkConstants.QUIZ_QUESTION_LIST));
	    int i = 0;
	    String correctAnswer = "";

	    for (WebElement question : questions) {
	        String questionText = question.getText().trim();
	        String cleanText = questionText.split("\\)", 2)[1].trim();
	        
	        if (cleanText.equalsIgnoreCase("Check for a victim's responsiveness by:")) {
	            cleanText = "Check for a victim"; 
	        }

	       if(courseType.equalsIgnoreCase("CPR Course Only")) {
	         correctAnswer = CPRCourseAnswer(cleanText);
	       }
	       else if(courseType.equalsIgnoreCase("Both - CPR & First Aid Course")) {
	         correctAnswer = CPRFirstAidCourseAnswer(cleanText);
	       }
	        if (!correctAnswer.isEmpty()) {
	        	
	            By answerLocator = By.xpath("(//h3[contains(text(),'" + cleanText + "')]/parent::div)[1]//label[contains(text(), '" + correctAnswer + "')]");
	            
	            WebUI.waitForElementClickable(answerLocator, 5);
	            WebUI.clickElementWithJs(answerLocator);
	            Thread.sleep(500);
	            i++;
	        }

	        // Click Next button after every 4 questions
	        if (i % 4 == 0 && i < totalQuestions) {
	            By nextButtonLocator = By.xpath(FrameworkConstants.QUIZ_NEXT_BUTTON);
	            WebUI.waitForElementVisible(nextButtonLocator, 5);
	            WebElement nextButton = WebUI.getWebElement(nextButtonLocator);

	            if (nextButton.isDisplayed() && nextButton.isEnabled()) {
	                WebUI.clickElementWithJs(nextButtonLocator);
	                Thread.sleep(1000);
	            }
	        }
	    }
	}

public void answer_all_questions() throws InterruptedException {
		
		
		WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_LIST), 10);
		
		
	    List<WebElement> questions = WebUI.getWebElements(By.xpath(FrameworkConstants.QUIZ_QUESTION_LIST));
	    int i = 0;

	    for (WebElement question : questions) {
	        String questionText = question.getText().trim();
	        String cleanText = questionText.split("\\)", 2)[1].trim();
	        
	      

	        // Fetch correct answer based on course type
	        String correctAnswer = getCorrectAnswer(cleanText);

	        if (!correctAnswer.isEmpty()) {
	        	
	            By answerLocator = By.xpath("(//h3[contains(text(),'" + cleanText + "')]/parent::div)[1]//label[contains(text(), '" + correctAnswer + "')]");
	            
	            WebUI.waitForElementClickable(answerLocator, 5);
	            WebUI.clickElementWithJs(answerLocator);
	            Thread.sleep(500);
	            i++;
	        }

	        // Click Next button after every 4 questions
	        if (i % 4 == 0 && i < 30) {
	            By nextButtonLocator = By.xpath(FrameworkConstants.QUIZ_NEXT_BUTTON);
	            WebUI.waitForElementVisible(nextButtonLocator, 5);
	            WebElement nextButton = WebUI.getWebElement(nextButtonLocator);

	            if (nextButton.isDisplayed() && nextButton.isEnabled()) {
	                WebUI.clickElementWithJs(nextButtonLocator);
	                Thread.sleep(1000);
	            }
	        }
	    }
	}
	
	public void question_and_wronganswer() throws InterruptedException {
		
		
		WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_LIST), 10);
		List<WebElement> questions = WebUI.getWebElements(By.xpath(FrameworkConstants.QUIZ_QUESTION_LIST));
		int i = 0;
		for (WebElement question : questions) {
			String questionText = question.getText().trim();
			String cleanText = questionText.split("\\)", 2)[1].trim();
			String correctAnswer = getwrongAnswer(cleanText);


			if (!correctAnswer.isEmpty()) {

//				WebUI.clickElementWithJs(
//						By.xpath("//div[@class='desktop_question_block']//label[contains(text(), '" + correctAnswer + "')]"));
//				Thread.sleep(10000);
				
				WebUI.clickElementWithJs(
					    By.xpath("(//h3[contains(text(),'" + cleanText + "')]/parent::div)[1]//label[contains(text(), '" + correctAnswer + "')]")
					);
				Thread.sleep(1000);

				i++;
			}
			if (i % 4 == 0 && i < 30) {
//				Thread.sleep(2000);

				WebElement nextButton = WebUI.getWebElement(By.xpath(FrameworkConstants.QUIZ_NEXT_BUTTON));

				if (nextButton.isDisplayed()) {
					WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_NEXT_BUTTON));
//					Thread.sleep(2000);
				}
			}

		}

	}

	public void submitQuiz() throws InterruptedException {
		WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_SUBMIT_BUTTON));
//		Thread.sleep(10000);

	}

	public void answerQuestions(int questionCount) throws InterruptedException {
		
		WebUI.waitForElementVisible(By.xpath(FrameworkConstants.QUIZ_QUESTION_LIST), 10);
		List<WebElement> questions = WebUI.getWebElements(By.xpath(FrameworkConstants.QUIZ_QUESTION_LIST));
		int answered = 0;

		for (WebElement question : questions) {
			if (answered >= questionCount)
				break;

			String questionText = question.getText().trim();
			String cleanText = questionText.split("\\) ")[1];
			String correctAnswer = getCorrectAnswer(cleanText); // Your logic here

			if (!correctAnswer.isEmpty()) {
				By answerLocator = By.xpath("//label[contains(text(),'" + correctAnswer+"')]/preceding-sibling::input[@class='input-radio-answer']");
				
				WebUI.clickElementWithJs(answerLocator);
				answered++;
			}

			// Click "Next" every 4 questions, or after last question in this batch
			if ((answered % 4 == 0 || answered == questionCount) && answered < 20) {
				WebElement nextButton = WebUI.getWebElement(By.xpath(FrameworkConstants.QUIZ_NEXT_BUTTON));
				if (nextButton != null && nextButton.isDisplayed()) {
					WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_NEXT_BUTTON));
					Thread.sleep(1000); // Adjust wait if needed
				}
			}
		}
	}

	public void answerQuestionsFrom13To20() throws InterruptedException {
	    int i = 12;
	    WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));

	 // Wait until there are more than 1 question elements available
	 wait.until(driver -> driver.findElements(By.xpath(FrameworkConstants.QUIZ_QUESTION_LIST)).size() > 1);
	 List<WebElement> questions;
	 try {

	    questions = WebUI.getWebElements(By.xpath(FrameworkConstants.QUIZ_QUESTION_LIST));
	 }
	 catch(StaleElementReferenceException e) {
		 
		 questions = WebUI.getWebElements(By.xpath(FrameworkConstants.QUIZ_QUESTION_LIST));
	 }
	    for (WebElement question : questions) {
	        String questionText = question.getText().trim();

	        // Check if the question text contains the expected pattern and split it
	        String cleanText = "";
	        if (questionText.contains(") ")) {
	            String[] splitText = questionText.split("\\) ");
	            if (splitText.length > 1) {
	                cleanText = splitText[1];
	            } 

	        // Get the correct answer based on the clean question text
	        String correctAnswer = getCorrectAnswer(cleanText); // This should return something like "D. Both B and C"

	        if (!correctAnswer.isEmpty()) {
	            // Corrected XPath to locate <input> preceding the matching <label>
	        
	            By answerLocator = By.xpath("//label[contains(text(),'" + correctAnswer+"')]/preceding-sibling::input[@class='input-radio-answer']");
	            WebUI.clickElementWithJs(answerLocator);
	            i++;
	        }
	        if(questionText.contains("What should you do if someone is on fire?")) {
	            By answerLocator = By.xpath("(//label[contains(text(),'" + correctAnswer+"')]/preceding-sibling::input[@class='input-radio-answer'])[2]");
	            WebUI.clickElementWithJs(answerLocator);
	            i++;
	        	        }
	        

	        // Click "Next" every 4 answers
	        if (i % 4 == 0 && i < 20) {
	            WebElement nextButton = WebUI.getWebElement(By.xpath(FrameworkConstants.QUIZ_NEXT_BUTTON));
	            if (nextButton != null && nextButton.isDisplayed()) {
	                WebUI.clickElementWithJs(By.xpath(FrameworkConstants.QUIZ_NEXT_BUTTON));
	            }
	        }
	        }
	    }
	}


	public void quiz_register(String firstName, String lastname, String phonenumber, String emailaddress,
			String username, String password, String confirmpassword) throws InterruptedException {

		String dateTime = new java.text.SimpleDateFormat("yyyyMMddHHmmss").format(new java.util.Date());
		String emailAddress = emailaddress.replace("john.doe", "john.doe" + dateTime);

		String Username = username.replace("johndoe", "johndoe" + dateTime);

		WebUI.setText(By.xpath(FrameworkConstants.QUIZ_REGISTER_FIRSTNAME), firstName);

		WebUI.getJsExecutor().executeScript("document.getElementById('first_name').blur();");

		WebUI.setText(By.xpath(FrameworkConstants.QUIZ_REGISTER_LASTNAME), lastname);
		WebUI.clickElement(By.xpath(FrameworkConstants.QUIZ_REGISTER_PHONE));
		WebUI.setText(By.xpath(FrameworkConstants.QUIZ_REGISTER_PHONE), phonenumber);

		WebUI.setText(By.xpath(FrameworkConstants.QUIZ_REGISTER_EMAIL), emailAddress);

		WebUI.setText(By.xpath(FrameworkConstants.QUIZ_REGISTER_USERNAME), Username);
		WebUI.setText(By.xpath(FrameworkConstants.QUIZ_REGISTER_PASSWORD), password);
		WebUI.setText(By.xpath(FrameworkConstants.QUIZ_REGISTER_CONFIRMPASSWORD), confirmpassword);
		WebUI.clickElement(By.xpath(FrameworkConstants.QUIZ_REGISTER_BUTTON));

	}
	public String getCorrectAnswer(String courseType, String questionText) {
	    switch (courseType.toLowerCase()) {
	        case "both - cpr & first aid course":
	            return getCprFirstAidAnswer(questionText);
	        case "all course combo":
	            return getAllCourseComboAnswer(questionText);
	        case "cpr course only":
	            return getSingleCourseAnswer(questionText);
	        case "cpr course":
	        	return getAllCourseComboAnswer(questionText);
	        default:
	            return "";
	    }
	}
	
	public String CPRCourseAnswer(String questionText) {

	    switch (questionText) {

	        case "What is Hands-Only CPR?":
	            return "Both B and C";

	        case "What should you check for before you respond to an emergency situation?":
	            return "Your safety";

	        case "What is the recommended rate for performing chest compressions for victims of all ages?":
	            return "At least 100 to 120 compressions per minute";

	        case "Check for a victim":
	            return "Trying to wake him up";

	        case "What is the correct hand placement when performing chest compressions on an adult?":
	            return "Place one hand on top of the other, interlacing the fingers";

	        case "When performing CPR on an adult, you should push the chest at least _____ inches deep.":
	            return "2 inches, but no more than 2.4";

	        case "You are giving CPR compressions, while a coworker is giving breaths. What should you do after about 5 cycles of compressions when you are tired?":
	            return "Have your coworker begin compressions immediately";

	        case "What steps should you follow to open the airway?":
	            return "Tilt the head back and lift the chin";

	        case "The most common airway obstruction in an adult is _______.":
	            return "The tongue";

	        case "How long should each of the two breaths be for an adult?":
	            return "1 second each";

	        case "During infant CPR, you should push down ______ inches deep at a rate of at least ______ compressions per minute.":
	            return "1.5, 100 to 120";

	        case "When giving chest compressions to an infant you should use _____.":
	            return "2 fingers";

	        case "When caring for an unresponsive infant or child, what should you do before calling 9-1-1?":
	            return "Care first and provide about 5 cycles of CPR";

	        case "Before pushing the \"shock\" button on an AED, you should _______.":
	            return "Make sure no one is touching the victim";

	        case "What is the universal choking sign?":
	            return "Holding the neck with one or both hands";

	        case "When helping a choking child, you should give ________.":
	            return "Thrusts into the abdomen";

	        default:
	            return "";
	    }
	}

	
	
	
	
	public String getCorrectAnswer(String questionText) {

		switch (questionText) {
	    case "The bloodborne pathogens course teaches you:":
	        return "How to protect yourself and others should you be exposed to blood or blood-containing materials";
	    case "Bloodborne pathogens are also found in other potentially infectious materials (OPIM) such as:":
	        return "All of the above";
	    case "What does HIV (Human Immunodeficiency Virus) do to the body?":
	        return "It weakens your immune system by attacking infection-fighting cells";
	    case "HIV can lead to AIDS.":
	        return "TRUE";
	    case "HBV and HCV primarily damage which organ?":
	        return "Liver";
	    case "What is an example of personal protective equipment?":
	        return "Goggles (eye protection)";
	    case "Your colleague had a nosebleed. After you put on protective equipment, clean the spill, and remove your gloves, what should you do next to reduce risk?":
	        return "Wash your hands with soap and large amounts of water";
	    case "How can you protect yourself from exposure to bloodborne pathogens?":
	        return "All of the above";
	    case "Needles and sharps must be disposed of in a __________.":
	        return "Puncture-resistant, sharps disposal container";
	    case "What should a biohazard symbol look like?":
	        return "Must have a fluorescent orange background with the international biohazard symbol";
	    case "What is Hands-Only CPR?":
	        return "Both B and C";
	    case "What should you check for before you respond to an emergency situation?":
	        return "Your safety";
	    case "What is the recommended rate for performing chest compressions for victims of all ages?":
	        return "At least 100 to 120 compressions per minute";
	    case "What is the correct hand placement when performing chest compressions on an adult?":
	        return "Place one hand on top of the other, interlacing the fingers";
	    case "When performing CPR on an adult, you should push the chest at least _____ inches deep.":
	        return "2 inches, but no more than 2.4";
	    case "What steps should you follow to open the airway?":
	        return "Tilt the head back and lift the chin";
	    case "During infant CPR, you should push down ______ inches deep at a rate of at least ______ compressions per minute.":
	        return "1.5, 100 to 120";
	    case "When giving chest compressions to an infant you should use _____.":
	        return "2 fingers";
	    case "Before pushing the \"shock\" button on an AED, you should _______.":
	        return "All of the above";
	    case "When helping a choking child, you should give ________.":
	        return "Thrusts into the abdomen";
	    case "What should you do if someone is on fire?":
	        return "Both A and B";
	    case "Which of these is NOT a nervous system emergency?":
	        return "Allergic reaction";
	    case "A patient suffering from an _________ attack would carry an inhaler.":
	        return "Asthma";
	    case "The two major classifications of wounds are:":
	        return "Open wounds and closed wounds";
	    case "For which medical emergency would one use an epinephrine drug or epi-pen?":
	        return "Allergy emergency";
	    case "What is an allergic reaction?":
	        return "When something a person is allergic to enters the body";
	    case "What step should you take if a person is having a seizure?":
	        return "Remove nearby objects that may hurt the person";
	    case "If you are stung by a wasp or a bee, and they leave behind a poison sac, you should NOT ______.":
	        return "Squeeze the sac";
	    case "If you experience a sprain or strain, what method should you follow?":
	        return "Follow RICE: rest, immobilize, cold and elevate";
	    case "Which of the following are causes for choking emergencies?":
	        return "Swallowing hard objects, such as marbles";
	        
	        
	        
	        
	        
	        
	        
	    default:
	        return "";
	}

	}
	public String getAllCourseComboAnswer(String questionText) {

		switch (questionText) {
	    case "The bloodborne pathogens course teaches you:":
	        return "How to protect yourself and others should you be exposed to blood or blood-containing materials";
	    case "Bloodborne pathogens are also found in other potentially infectious materials (OPIM) such as:":
	        return "All of the above";
	    case "What does HIV (Human Immunodeficiency Virus) do to the body?":
	        return "It weakens your immune system by attacking infection-fighting cells";
	    case "HIV can lead to AIDS.":
	        return "TRUE";
	    case "HBV and HCV primarily damage which organ?":
	        return "Liver";
	    case "What is an example of personal protective equipment?":
	        return "Goggles (eye protection)";
	    case "Your colleague had a nosebleed. After you put on protective equipment, clean the spill, and remove your gloves, what should you do next to reduce risk?":
	        return "Wash your hands with soap and large amounts of water";
	    case "How can you protect yourself from exposure to bloodborne pathogens?":
	        return "All of the above";
	    case "Needles and sharps must be disposed of in a __________.":
	        return "Puncture-resistant, sharps disposal container";
	    case "What should a biohazard symbol look like?":
	        return "Must have a fluorescent orange background with the international biohazard symbol";
	    case "What is Hands-Only CPR?":
	        return "Both B and C";
	    case "What should you check for before you respond to an emergency situation?":
	        return "Your safety";
	    case "What is the recommended rate for performing chest compressions for victims of all ages?":
	        return "At least 100 to 120 compressions per minute";
	    case "What is the correct hand placement when performing chest compressions on an adult?":
	        return "Place one hand on top of the other, interlacing the fingers";
	    case "When performing CPR on an adult, you should push the chest at least _____ inches deep.":
	        return "2 inches, but no more than 2.4";
	    case "What steps should you follow to open the airway?":
	        return "Tilt the head back and lift the chin";
	    case "During infant CPR, you should push down ______ inches deep at a rate of at least ______ compressions per minute.":
	        return "1.5, 100 to 120";
	    case "When giving chest compressions to an infant you should use _____.":
	        return "2 fingers";
	    case "Before pushing the \"shock\" button on an AED, you should _______.":
	        return "All of the above";
	    case "When helping a choking child, you should give ________.":
	        return "Thrusts into the abdomen";
	    case "What should you do if someone is on fire?":
	        return "Both A and B";
	    case "Which of these is NOT a nervous system emergency?":
	        return "Allergic reaction";
	    case "A patient suffering from an _________ attack would carry an inhaler.":
	        return "Asthma";
	    case "The two major classifications of wounds are:":
	        return "Open wounds and closed wounds";
	    case "For which medical emergency would one use an epinephrine drug or epi-pen?":
	        return "Allergy emergency";
	    case "What is an allergic reaction?":
	        return "When something a person is allergic to enters the body";
	    case "What step should you take if a person is having a seizure?":
	        return "Remove nearby objects that may hurt the person";
	    case "If you are stung by a wasp or a bee, and they leave behind a poison sac, you should NOT ______.":
	        return "Squeeze the sac";
	    case "If you experience a sprain or strain, what method should you follow?":
	        return "Follow RICE: rest, immobilize, cold and elevate";
	    case "Which of the following are causes for choking emergencies?":
	        return "Swallowing hard objects, such as marbles";
	    default:
	        return "";
	}

	}
	
	public String CPRFirstAidCourseAnswer(String questionText) {
	    switch (questionText) {
	        case "What is Hands-Only CPR?":
	            return "Both B and C";
	        case "What should you check for before you respond to an emergency situation?":
	            return "Your safety";
	        case "What is the recommended rate for performing chest compressions for victims of all ages?":
	            return "At least 100 to 120 compressions per minute";
	        case "What is the correct hand placement when performing chest compressions on an adult?":
	            return "Place one hand on top of the other, interlacing the fingers";
	        case "When performing CPR on an adult, you should push the chest at least _____ inches deep.":
	            return "2 inches, but no more than 2.4";
	        case "What steps should you follow to open the airway?":
	            return "Tilt the head back and lift the chin";
	        case "During infant CPR, you should push down ______ inches deep at a rate of at least ______ compressions per minute.":
	            return "1.5, 100 to 120";
	        case "When giving chest compressions to an infant you should use _____.": 
	            return "2 fingers";
	        case "Before pushing the \"shock\" button on an AED, you should _______.":
	            return "Make sure no one is touching the victim";
	        case "When helping a choking child, you should give ________.":
	            return "Thrusts into the abdomen";
	        case "What should you do if someone is on fire?":
	            return "Both A and B";
	        case "Which of these is NOT a nervous system emergency?":
	            return "Heart attack";
	        case "A patient suffering from an _________ attack would carry an inhaler.":
	            return "Asthma";
	        case "The two major classifications of wounds are:":
	            return "Open wounds and closed wounds";
	        case "For which medical emergency would one use an epinephrine drug or epi-pen?":
	            return "Allergy emergency";
	        case "What is an allergic reaction?":
	            return "When something a person is allergic to enters the body";
	        case "What step should you take if a person is having a seizure?":
	            return "Remove nearby objects that may hurt the person";
	        case "If you are stung by a wasp or a bee, and they leave behind a poison sac, you should NOT ______.":
	            return "Squeeze the sac";
	        case "If you experience a sprain or strain, what method should you follow?":
	            return "Follow RICE: rest, immobilize, cold and elevate";
	        case "Which of the following are causes for choking emergencies?":
	            return "Both A and B";
	        default:
	            return "Question not found";
	    }
	}

	
	public String getCprFirstAidAnswer(String questionText) {

		switch (questionText) {
		case "What is Hands-Only CPR?":
	        return "Both B and C";
	    case "What should you check for before you respond to an emergency situation?":
	        return "Your safety";
	    case "What is the recommended rate for performing chest compressions for victims of all ages?":
	        return "At least 100 to 120 compressions per minute";
	    case "What is the correct hand placement when performing chest compressions on an adult?":
	        return "Place one hand on top of the other, interlacing the fingers";
	    case "When performing CPR on an adult, you should push the chest at least _____ inches deep.":
	        return "2 inches, but no more than 2.4";
	    case "What steps should you follow to open the airway?":
	        return "Tilt the head back and lift the chin";
	    case "During infant CPR, you should push down ______ inches deep at a rate of at least ______ compressions per minute.":
	        return "1.5, 100 to 120";
	    case "When giving chest compressions to an infant you should use _____.": 
	        return "2 fingers";
	    case "Before pushing the \"shock\" button on an AED, you should _______.":
	        return "Make sure no one is touching the victim";
	    case "When helping a choking child, you should give ________.":
	        return "Thrusts into the abdomen";
	    case "What should you do if someone is on fire?":
	        return "Both A and B";
	    case "Which of these is NOT a nervous system emergency?":
	        return "Heart attack";
	    case "A patient suffering from an _________ attack would carry an inhaler.":
	        return "Asthma";
	    case "The two major classifications of wounds are:":
	        return "Open wounds and closed wounds";
	    case "For which medical emergency would one use an epinephrine drug or epi-pen?":
	        return "Allergy emergency";
	    case "What is an allergic reaction?":
	        return "When something a person is allergic to enters the body";
	    case "What step should you take if a person is having a seizure?":
	        return "Remove nearby objects that may hurt the person";
	    case "If you are stung by a wasp or a bee, and they leave behind a poison sac, you should NOT ______.":
	        return "Squeeze the sac";
	    case "If you experience a sprain or strain, what method should you follow?":
	        return "Follow RICE: rest, immobilize, cold and elevate";
	    case "Which of the following are causes for choking emergencies?":
	        return "Both A and B";
	    default:
	        return "";
	}
	}
	
	public String getSingleCourseAnswer(String questionText) {

		switch (questionText) {
	    case "What is Hands-Only CPR?":
	        return "Both B and C";
	    case "What should you check for before you respond to an emergency situation?":
	        return "Your safety";
	    case "What is the recommended rate for performing chest compressions for victims of all ages?":
	        return "At least 100 to 120 compressions per minute";
	    case "Check for a victim's responsiveness by:":
	        return "Tapping him and shouting, \"Are you okay?\"";
	    case "What is the correct hand placement when performing chest compressions on an adult?":
	        return "Place one hand on top of the other, interlacing the fingers";
	    case "When performing CPR on an adult, you should push the chest at least _____ inches deep.":
	        return "2 inches, but no more than 2.4";
	    case "You are giving CPR compressions, while a coworker is giving breaths. What should you do after about 5 cycles of compressions when you are tired?":
	        return "Have your coworker begin compressions immediately";
	    case "What steps should you follow to open the airway?":
	        return "Tilt the head back and lift the chin";
	    case "The most common airway obstruction in an adult is _______.":
	        return "The tongue";
	    case "How long should each of the two breaths be for an adult?":
	        return "1 second each";
	    case "During infant CPR, you should push down ______ inches deep at a rate of at least ______ compressions per minute.":
	        return "1.5, 100 to 120";
	    case "When giving chest compressions to an infant you should use _____.":
	        return "2 fingers";
	    case "When caring for an unresponsive infant or child, what should you do before calling 9-1-1?":
	        return "Care first and provide about 5 cycles of CPR";
	    case "Before pushing the \"shock\" button on an AED, you should _______.":
	        return "Make sure no one is touching the victim";
	    case "What is the universal choking sign?":
	        return "Holding the neck with one or both hands";
	    case "When helping a choking child, you should give ________.":
	        return "Thrusts into the abdomen";
	    default:
	        return "";
	}
	}
	public String getwrongAnswer(String questionText) {

		switch (questionText) {
	    case "The bloodborne pathogens course teaches you:":
	        return "Safe handling of blood without taking precautionary measures";
	    case "Bloodborne pathogens are also found in other potentially infectious materials (OPIM) such as:":
	        return "All of the above";
	    case "What does HIV (Human Immunodeficiency Virus) do to the body?":
	        return "It weakens your immune system by attacking infection-fighting cells";
	    case "HIV can lead to AIDS.":
	        return "TRUE";
	    case "HBV and HCV primarily damage which organ?":
	        return "Heart";
	    case "What is an example of personal protective equipment?":
	        return "Hair tie";
	    case "Your colleague had a nosebleed. After you put on protective equipment, clean the spill, and remove your gloves, what should you do next to reduce risk?":
	        return "Wash your hands with soap and large amounts of water";
	    case "How can you protect yourself from exposure to bloodborne pathogens?":
	        return "All of the above";
	    case "Needles and sharps must be disposed of in a __________.":
	        return "Black trash bag";
	    case "What should a biohazard symbol look like?":
	        return "Must have a fluorescent orange background with the international biohazard symbol";
	    case "What is Hands-Only CPR?":
	        return "Both B and C";
	    case "What should you check for before you respond to an emergency situation?":
	        return "Your safety";
	    case "What is the recommended rate for performing chest compressions for victims of all ages?":
	        return "At least 30 compressions per minute";
	    case "What is the correct hand placement when performing chest compressions on an adult?":
	        return "Place one hand on top of the other, interlacing the fingers";
	    case "When performing CPR on an adult, you should push the chest at least _____ inches deep.":
	        return "2 inches, but no more than 2.4";
	    case "What steps should you follow to open the airway?":
	        return "Tilt the head back and lift the chin";
	    case "During infant CPR, you should push down ______ inches deep at a rate of at least ______ compressions per minute.":
	        return "1.5, 100 to 120";
	    case "When giving chest compressions to an infant you should use _____.":
	        return "2 fingers";
	    case "Before pushing the \"shock\" button on an AED, you should _______.":
	        return "All of the above";
	    case "When helping a choking child, you should give ________.":
	        return "Thrusts into the abdomen";
	    case "What should you do if someone is on fire?":
	        return "Cover them with a dry blanket";
	    case "Which of these is NOT a nervous system emergency?":
	        return "Allergic reaction";
	    case "A patient suffering from an _________ attack would carry an inhaler.":
	        return "Asthma";
	    case "The two major classifications of wounds are:":
	        return "Old and new wounds";
	    case "For which medical emergency would one use an epinephrine drug or epi-pen?":
	        return "Allergy emergency";
	    case "What is an allergic reaction?":
	        return "When something a person is allergic to enters the body";
	    case "What step should you take if a person is having a seizure?":
	        return "Remove nearby objects that may hurt the person";
	    case "If you are stung by a wasp or a bee, and they leave behind a poison sac, you should NOT ______.":
	        return "Squeeze the sac";
	    case "If you experience a sprain or strain, what method should you follow?":
	        return "Rub ointment on the injury";
	    case "Which of the following are causes for choking emergencies?":
	        return "Breathing";
	    default:
	        return "";
	}

	}
	
	public String getCorrectAnswer1(String questionText) {
		switch (questionText) {
	    case "The bloodborne pathogens course teaches you:":
	        return "How to protect yourself and others should you be exposed to blood or blood-containing materials";
	    case "Bloodborne pathogens are also found in other potentially infectious materials (OPIM) such as:":
	        return "All of the above";
	    case "What does HIV (Human Immunodeficiency Virus) do to the body?":
	        return "It weakens your immune system by attacking infection-fighting cells";
	    case "HIV can lead to AIDS.":
	        return "TRUE";
	    case "HBV and HCV primarily damage which organ?":
	        return "Liver";
	    case "What is an example of personal protective equipment?":
	        return "Goggles (eye protection)";
	    case "Your colleague had a nosebleed. After you put on protective equipment, clean the spill, and remove your gloves, what should you do next to reduce risk?":
	        return "Wash your hands with soap and large amounts of water";
	    case "How can you protect yourself from exposure to bloodborne pathogens?":
	        return "All of the above";
	    case "Needles and sharps must be disposed of in a __________.":
	        return "Puncture-resistant, sharps disposal container";
	    case "What should a biohazard symbol look like?":
	        return "Must have a fluorescent orange background with the international biohazard symbol";
	    case "What is Hands-Only CPR?":
	        return "Both B and C";
	    case "What should you check for before you respond to an emergency situation?":
	        return "Your safety";
	    case "What is the recommended rate for performing chest compressions for victims of all ages?":
	        return "At least 100 to 120 compressions per minute";
	    case "What is the correct hand placement when performing chest compressions on an adult?":
	        return "Place one hand on top of the other, interlacing the fingers";
	    case "When performing CPR on an adult, you should push the chest at least _____ inches deep.":
	        return "2 inches, but no more than 2.4";
	    case "What steps should you follow to open the airway?":
	        return "Tilt the head back and lift the chin";
	    case "During infant CPR, you should push down ______ inches deep at a rate of at least ______ compressions per minute.":
	        return "1.5, 100 to 120";
	    case "When giving chest compressions to an infant you should use _____.":
	        return "2 fingers";
	    case "Before pushing the \"shock\" button on an AED, you should _______.":
	        return "All of the above";
	    case "When helping a choking child, you should give ________.":
	        return "Thrusts into the abdomen";
	    case "What should you do if someone is on fire?":
	        return "Both A and B";
	    case "Which of these is NOT a nervous system emergency?":
	        return "Allergic reaction";
	    case "A patient suffering from an _________ attack would carry an inhaler.":
	        return "Asthma";
	    case "The two major classifications of wounds are:":
	        return "Open wounds and closed wounds";
	    case "For which medical emergency would one use an epinephrine drug or epi-pen?":
	        return "Allergy emergency";
	    case "What is an allergic reaction?":
	        return "When something a person is allergic to enters the body";
	    case "What step should you take if a person is having a seizure?":
	        return "Remove nearby objects that may hurt the person";
	    case "If you are stung by a wasp or a bee, and they leave behind a poison sac, you should NOT ______.":
	        return "Squeeze the sac";
	    case "If you experience a sprain or strain, what method should you follow?":
	        return "Follow RICE: rest, immobilize, cold and elevate";
	    case "Which of the following are causes for choking emergencies?":
	        return "Both A and C";
	    default:
	        return "";
	}

	}


}