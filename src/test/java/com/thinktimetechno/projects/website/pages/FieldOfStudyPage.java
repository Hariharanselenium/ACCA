package com.thinktimetechno.projects.website.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.driver.DriverManager;
import com.thinktimetechno.keywords.WebUI;

public class FieldOfStudyPage {

    public void verify_fieldofstudytab() {
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(FrameworkConstants.FIELD_OF_STUDY_TAB)));
//        Assert.assertEquals(
//                WebUI.getTextElement(By.xpath(FrameworkConstants.FIELD_OF_STUDY_TAB)),
//                FrameworkConstants.FIELD_OF_STUDY_EXPECTED_TEXT
//        );
       Assert.assertTrue(WebUI.getTextElement(By.xpath(FrameworkConstants.FIELD_OF_STUDY_TAB)).trim().toLowerCase().equals(FrameworkConstants.FIELD_OF_STUDY_EXPECTED_TEXT.trim().toLowerCase()));
    }  

    public void verify_AreyouHealthcareProvidertab() {
        WebUI.waitForPageLoaded();
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(30));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(FrameworkConstants.HEALTHCARE_PROVIDER_TAB)));
        Assert.assertEquals(
        	    WebUI.getTextElement(By.xpath(FrameworkConstants.HEALTHCARE_PROVIDER_TAB)).trim().toLowerCase(),
        	    FrameworkConstants.HEALTHCARE_PROVIDER_EXPECTED_TEXT.trim().toLowerCase(),
        	    "Healthcare provider tab text does not match (case-insensitive check)."
        	);
;
    } 

	public void select_healthcare_provider(String page) {
		WebUI.clickElementWithJs(By.xpath("//div/a[contains(text(),'" + page + "')]"));
		//a[contains(text(), "Yes, I'm a healthcare provider")]
	}

	public void select_healthcareprovider(String page) {
	    WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
	    
	    String xpath = "//a[contains(text(),\"" + page + "\")]";
	    
	    wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));

	    WebUI.clickElement(By.xpath(xpath));
	}
}
