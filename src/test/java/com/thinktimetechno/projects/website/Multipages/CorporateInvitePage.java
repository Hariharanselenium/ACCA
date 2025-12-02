package com.thinktimetechno.projects.website.Multipages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class CorporateInvitePage {

    public void Invite_New_Employees_page_validation(String page) {
        String page1 = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_INVITE_NEW_EMPLOYEES_H2));
        Assert.assertEquals(page1, page);
    }

    public void invite_employee_detail(String firstName, String lastname, String emailAddress, String phonenumber) {
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_FIRST_NAME_INPUT), firstName);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_LAST_NAME_INPUT), lastname);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_EMAIL_ADDRESS_INPUT), emailAddress);
        WebUI.setText(By.xpath(FrameworkConstants.GROUP_PHONE_NUMBER_INPUT), phonenumber);
    }

    public void next_button() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_NEXT_BUTTON));
    }

    public void Select_Courses_page_validation(String course) {
        String course1 = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_SELECT_COURSES_H3));
        Assert.assertEquals(course1, course);
    }

    public void fillEmployeeDetails(int rowIndex, String firstName, String lastName, String email, String phoneNumber) {
        WebUI.setText(By.xpath("(" + FrameworkConstants.GROUP_FIRST_NAME_INPUT + ")[" + rowIndex + "]"), firstName);
        WebUI.setText(By.xpath("(" + FrameworkConstants.GROUP_LAST_NAME_INPUT + ")[" + rowIndex + "]"), lastName);
        WebUI.setText(By.xpath("(" + FrameworkConstants.GROUP_EMAIL_ADDRESS_INPUT + ")[" + rowIndex + "]"), email);
        WebUI.setText(By.xpath("(" + FrameworkConstants.GROUP_PHONE_NUMBER_INPUT + ")[" + rowIndex + "]"), phoneNumber);
    }

    public void confirmation_page_validation() {
        String course1 = WebUI.getTextElement(By.xpath(FrameworkConstants.GROUP_CONFIRMATION_SUBTITLE_DIV));
        System.out.println(course1);
    }

    public void paymentselection(String payment) {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_PAYMENT_DROPDOWN_SPAN));
        WebUI.sendKeys(By.className(FrameworkConstants.GROUP_PAYMENT_TYPE_CLASS), Keys.DOWN);
        WebUI.sendKeys(By.className(FrameworkConstants.GROUP_PAYMENT_TYPE_CLASS), Keys.ENTER);
    }

    public void groupcodeselection() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_GROUP_CODE_DROPDOWN_DIV));
        WebUI.clickElement(By.xpath(FrameworkConstants.GROUP_GROUP_CODE_OPTION_2));
    }

    public void submit_assign_course_button() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.GROUP_SUBMIT_ASSIGN_COURSE_BUTTON));
    }
    public void Invite_page_validation() {
        Assert.assertTrue(WebUI.getPageTitle().contains("Invite | Groupadmin - American Health Care Academy"));
    }
}
