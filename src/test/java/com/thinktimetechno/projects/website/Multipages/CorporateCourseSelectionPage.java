package com.thinktimetechno.projects.website.Multipages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.thinktimetechno.driver.DriverManager;
import com.thinktimetechno.keywords.WebUI;
import com.thinktimetechno.constants.FrameworkConstants;

public class CorporateCourseSelectionPage {
	
	
	public static List<String > GroupCODES;
	
    public void verifyMinimumCourseCountAlert() {
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(5));

        // Wait for the alert to be present
        wait.until(ExpectedConditions.alertIsPresent());

        // Get the alert text
        String alertText = DriverManager.getDriver().switchTo().alert().getText();
        System.out.println("Alert message displayed: " + alertText);

        // Assert the alert message
        Assert.assertEquals(alertText, "The total number of courses per invoice must be at least 5!",
                "Alert message did not match expected text!");

        // Accept (close) the alert
        WebUI.alertAccept();
    }


 
   
    
    public void printAllCourseCodes() {
    	
    	GroupCODES=WebUI.getListElementsText(By.xpath(FrameworkConstants.GROUP_DISCOUNT_CODES));
    	
    	
    	
//        List<WebElement> courseElements = WebUI.getWebElements(
//            By.xpath(FrameworkConstants.GROUP_DISCOUNT_CODES)
//        );
//
//        System.out.println("Total Course Codes Found: " + courseElements.size());
        
        for (String GroupCODE : GroupCODES) {
            System.out.println(GroupCODE);
        }
    }


 
    public void setCourseQuantity(String courseName, int quantity) {
        // Build dynamic XPath based on the course name
        String xpath = String.format("//div[@class='IvoiceDetails']//ul//li[text()='"+courseName+"']/preceding-sibling::li//input[@class='paytextInputzipI']", courseName);
        
        // Locate the input element
        WebElement qtyInput = WebUI.getWebElement(By.xpath(xpath));
        
        // Clear existing value and set new quantity
        qtyInput.clear();
        qtyInput.sendKeys(String.valueOf(quantity));
    }


    
    
    public void groupUserEnterQuantityForCourse(int quantity, String courseName) {
        List<WebElement> courseBlocks = WebUI.getWebElements(By.xpath(FrameworkConstants.GROUP_COURSE_BLOCKS));

        boolean courseFound = false;

        for (WebElement courseBlock : courseBlocks) {
            if (!courseBlock.isDisplayed()) {
                continue;
            }

            try {
                WebElement titleElement = courseBlock.findElement(By.xpath(FrameworkConstants.GU_CPR_COURSETITLE));
                String titleText = titleElement.getText();
                System.out.println("Course found: " + titleText);

                if (titleText.equalsIgnoreCase(courseName)) {

                    // use template and String.format to build xpath for the quantity input
                    String quantityXpath = String.format(FrameworkConstants.GROUP_QUANTITY_INPUT_XPATH_TEMPLATE, courseName);
                    WebElement quantityelement = WebUI.getWebElement(By.xpath(quantityXpath));
                    quantityelement.clear();
                    quantityelement.sendKeys(String.valueOf(quantity));
                    System.out.println("Set quantity " + quantity + " for course: " + titleText);
                    courseFound = true;
                    break;
                }
            } catch (Exception e) {
                System.out.println("Error while processing a courseBlock: " + e.getMessage());
            }
        }

        if (!courseFound) {
            System.out.println("Course '" + courseName + "' not found or not visible.");
        }
    }

   
  
}
