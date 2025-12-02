package com.thinktimetechno.projects.website.Multipages;

import java.io.File;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.thinktimetechno.driver.DriverManager;
import com.thinktimetechno.keywords.WebUI;
import com.thinktimetechno.constants.FrameworkConstants;

public class CorporateDashboardPage {

    public void verifyDashboardPageDisplays() {
        WebUI.waitForPageLoaded();
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(60));
        wait.until(ExpectedConditions.titleContains(FrameworkConstants.GROUP_DASHBOARD_PAGE));

        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.GROUP_DASHBOARD_PAGE));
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

    


    public void invite_employee_button() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_INVITE_NEW_EMPLOYEE_LINK_2));
    }

 
    public void employees_button() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_EMPLOYEES_LINK));
    }

    public void export_button() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_EXPORT_BUTTON));
    }

    public void verifyAndDeleteExportedFile(String fileName) throws InterruptedException {
        String projectPath = System.getProperty("user.dir");
        String downloadPath = projectPath + "\\src\\test\\resources\\EmployeeList";
        File file = new File(downloadPath + "\\" + fileName);

        // Wait for the file to download
        Thread.sleep(5000); // You can later add dynamic waiting logic

        if (file.exists()) {
            System.out.println("✅ File downloaded: " + fileName);
            if (file.delete()) {
                System.out.println("🗑️ File deleted after validation.");
            } else {
                System.out.println("⚠️ File exists but couldn't be deleted.");
            }
        } else {
            throw new AssertionError("❌ File not downloaded: " + fileName);
        }
    }

    public void verifyAndDeleteDynamicFile(String startsWithName) {
        String downloadPath = System.getProperty("user.dir") + "\\src\\test\\resources\\Downloads";
        File folder = new File(downloadPath);

        File downloadedFile = null;
        boolean fileFound = false;

        for (int i = 0; i < 30; i++) {
            File[] files = folder.listFiles((dir, name) -> name.startsWith(startsWithName) && name.endsWith(".csv"));

            if (files != null && files.length > 0) {
                downloadedFile = files[0]; // if multiple, you can sort by latest too
                fileFound = true;
                break;
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        Assert.assertTrue(fileFound);
        System.out.println("File downloaded: " + downloadedFile.getName());

        // Delete if needed
        if (downloadedFile != null && downloadedFile.delete()) {
            System.out.println("File deleted after validation.");
        }
    }
    
 //CPRCARE
    
    public void cpr_verifyDashboardPageDisplays() {
        WebUI.waitForPageLoaded();
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(60));
        wait.until(ExpectedConditions.titleContains("Addeditinvoice | Groupadmin - American CPR Care Association"));

        Assert.assertTrue(WebUI.verifyPageTitleContains("Addeditinvoice | Groupadmin - American CPR Care Association"));
    }
    
    
    
    
    public void cpr_verifyDashboardPageviaLogin() {
    	
        WebUI.waitForPageLoaded();
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(60));
        wait.until(ExpectedConditions.titleContains("Groupadmin - American CPR Care Association"));

        Assert.assertTrue(WebUI.verifyPageTitleContains("Groupadmin - American CPR Care Association"));
    }
    
    public void cpr_click_logout() {
    //	WebUI.alertAccept();
    	WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GU_CPRCARE_LOGOUT));
    	
    }
    
    //CPR - Invoice Page Validation
 
    public void click_group_profile_tab() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_PROFILE_TAB));
    }
    
 

    public void click_InviteNewEmployee() {
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_INVITE_NEW_EMPLOYEE_LINK));
    }
 
 
  
}
