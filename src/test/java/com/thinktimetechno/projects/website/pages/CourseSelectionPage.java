package com.thinktimetechno.projects.website.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.thinktimetechno.constants.FrameworkConstants;
import com.thinktimetechno.keywords.WebUI;

public class CourseSelectionPage {

    public void verify_coursePageDisplays() {
        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.COURSE_PAGE_TITLE));
    }

    public void verify_thanksPageDisplays() throws InterruptedException {
//        Thread.sleep(4000);
        WebElement billing = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.THANK_YOU_MESSAGE));
        Assert.assertEquals(billing.getText(), FrameworkConstants.THANKS_FOR_ORDER_MSG);
    }
    
    public void verify_course_tab() {
        WebElement courseTab = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.COURSE_TAB));
        Assert.assertEquals(courseTab.getText(), FrameworkConstants.COURSE_TAB_EXPECTED);
    }
    
    public void verifyThankYouPage() throws InterruptedException {
    	Thread.sleep(5000);
        WebElement billing = WebUI.waitForElementVisible(By.xpath(FrameworkConstants.THANK_YOU_MESSAGE));
        Assert.assertEquals(billing.getText(), FrameworkConstants.THANKS_FOR_ORDER_MSG);
        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.CONTINUOUS_EDUCATION_TITLE));
    }

    public void verify_cartPageDisplays() {
        Assert.assertTrue(WebUI.verifyPageTitleContains(FrameworkConstants.CART_PAGE_TITLE));
    }

  
	public void select_course(String course) {
		WebUI.clickElement(By.xpath("(//a[contains(text(),'" + course + "')])[1]"));
	}

    public void tap_handson() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.HANDSON_KIT));
    }

    public void addtocart() {
        WebUI.clickElement(By.xpath(FrameworkConstants.ALL_COURSES_BUTTON));
    }

    public void checkoutbutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.CHECKOUT_BUTTON));
    }

    public void coursesearch(String course) {
        WebUI.setText(By.xpath(FrameworkConstants.SEARCH_INPUT), course);
    }

    public void searchbutton() {
        WebUI.clickElement(By.xpath(FrameworkConstants.SEARCH_BUTTON));
    }

    public void selectcourse(String courseName) {
	    String xpath = "//h3[normalize-space()='" + courseName + "']" +
                "/ancestor::div[contains(@class,'allcourses_list-item')]" +
                "//button[contains(text(),'Add to Cart')]";
 WebUI.clickElement(By.xpath(xpath));

    }

    public void close_button() {
        WebUI.clickElementWithJs(By.xpath(FrameworkConstants.CLOSE_CART_BUTTON));
    }

    public void clickAddToCartByProduct(String productTitle) {
        List<WebElement> products = WebUI.getWebElements(By.xpath(FrameworkConstants.STORE_ITEM));
        for (WebElement product : products) {
            WebElement title = product.findElement(By.xpath(FrameworkConstants.STORE_ITEM_TITLE));
            if (title.getText().contains(productTitle)) {
                WebElement addToCartBtn = product.findElement(By.xpath(FrameworkConstants.ADD_TO_CART_BY_PRODUCT));
                addToCartBtn.click();
                break;
            }
        }
    }

    public void selectCourseByProduct(String productTitle, String courseName) {
        List<WebElement> products = WebUI.getWebElements(By.xpath(FrameworkConstants.STORE_ITEM));
        for (WebElement product : products) {
            WebElement title = product.findElement(By.xpath(FrameworkConstants.STORE_ITEM_TITLE));
            if (title.getText().contains(productTitle)) {
                WebElement courseDropdown = product.findElement(By.xpath(FrameworkConstants.COURSE_DROPDOWN_BY_PRODUCT));
                new Select(courseDropdown).selectByVisibleText(courseName);
                break;
            }
        }
    }
    public void ce_certificate_addtocart() {
        List<WebElement> products = WebUI.getWebElements(By.xpath(FrameworkConstants.STORE_ITEM));
        for (WebElement product : products) {
            WebElement title = product.findElement(By.xpath(FrameworkConstants.STORE_ITEM_TITLE));
            if (title.getText().contains(FrameworkConstants.CE_CERTIFICATE_TITLE)) {
                WebElement addToCartBtn = product.findElement(By.xpath(FrameworkConstants.CE_CERTIFICATE_ADD_TO_CART));
                addToCartBtn.click();
                break;
            }
        }
    }

    public void ce_certificate_quantity(String quantity) {
        List<WebElement> products = WebUI.getWebElements(By.xpath(FrameworkConstants.STORE_ITEM));
        for (WebElement product : products) {
            WebElement title = product.findElement(By.xpath(FrameworkConstants.STORE_ITEM_TITLE));
            if (title.getText().contains(FrameworkConstants.CE_CERTIFICATE_TITLE)) {
                WebElement quantityDropdown = product.findElement(By.xpath(FrameworkConstants.CE_CERTIFICATE_QUANTITY_DROPDOWN));
                new Select(quantityDropdown).selectByVisibleText(quantity);
                break;
            }
        }
    }

    public void ce_certificate(String courseName) {
        List<WebElement> products = WebUI.getWebElements(By.xpath(FrameworkConstants.STORE_ITEM));
        for (WebElement product : products) {
            WebElement title = product.findElement(By.xpath(FrameworkConstants.STORE_ITEM_TITLE));
            if (title.getText().contains(FrameworkConstants.CE_CERTIFICATE_TITLE)) {
                WebElement courseDropdown = product.findElement(By.xpath(FrameworkConstants.CE_CERTIFICATE_COURSE_DROPDOWN));
                new Select(courseDropdown).selectByVisibleText(courseName);
                break;
            }
        }
    }

    public void selectQuantityByProduct(String productTitle, String quantity) {
        List<WebElement> products = WebUI.getWebElements(By.xpath(FrameworkConstants.STORE_ITEM));
        for (WebElement product : products) {
            WebElement title = product.findElement(By.xpath(FrameworkConstants.STORE_ITEM_TITLE));
            if (title.getText().contains(productTitle)) {
                WebElement quantityDropdown = product.findElement(By.xpath(FrameworkConstants.QUANTITY_DROPDOWN_BY_PRODUCT));
                new Select(quantityDropdown).selectByVisibleText(quantity);
                break;
            }
        }
    }
}
