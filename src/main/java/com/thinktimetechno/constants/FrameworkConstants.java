/*
 * Copyright (c) 2022 Anh Tester
 * Automation Framework Selenium
 */

package com.thinktimetechno.constants;

import com.thinktimetechno.helpers.Helpers;
import com.thinktimetechno.helpers.PropertiesHelpers;
import com.thinktimetechno.utils.ReportUtils;

import java.io.File;

public final class FrameworkConstants {

    private FrameworkConstants() {
    }

    static {
        PropertiesHelpers.loadAllFiles();
        System.out.println("Data From FrameworkConstants: " + PropertiesHelpers.getProperties());
    }

    public static final String PROJECT_PATH = Helpers.getCurrentDir();
    public static final String EXCEL_DATA_FILE_PATH = PropertiesHelpers.getValue("EXCEL_DATA_FILE_PATH");
    public static final String JSON_DATA_FILE_PATH = PropertiesHelpers.getValue("JSON_DATA_FILE_PATH");

    public static final String BROWSER = PropertiesHelpers.getValue("BROWSER");
    public static final String URL_CRM = PropertiesHelpers.getValue("URL_CRM");
    public static final String REMOTE_URL = PropertiesHelpers.getValue("REMOTE_URL");
    public static final String REMOTE_PORT = PropertiesHelpers.getValue("REMOTE_PORT");
    public static final String PROJECT_NAME = PropertiesHelpers.getValue("PROJECT_NAME");
    public static final String REPORT_TITLE = PropertiesHelpers.getValue("REPORT_TITLE");
    public static final String EXTENT_REPORT_NAME = PropertiesHelpers.getValue("EXTENT_REPORT_NAME");
    public static final String EXTENT_REPORT_FOLDER = PropertiesHelpers.getValue("EXTENT_REPORT_FOLDER");
    public static final String EXPORT_VIDEO_PATH = PropertiesHelpers.getValue("EXPORT_VIDEO_PATH");
    public static final String EXPORT_CAPTURE_PATH = PropertiesHelpers.getValue("EXPORT_CAPTURE_PATH");
    public static final String SEND_REPORT_TO_TELEGRAM = PropertiesHelpers.getValue("SEND_REPORT_TO_TELEGRAM");
    public static final String TELEGRAM_TOKEN = PropertiesHelpers.getValue("TELEGRAM_TOKEN");
    public static final String TELEGRAM_CHATID = PropertiesHelpers.getValue("TELEGRAM_CHATID");
    public static final String AUTHOR = PropertiesHelpers.getValue("AUTHOR");
    public static final String TARGET = PropertiesHelpers.getValue("TARGET");
    public static final String HEADLESS = PropertiesHelpers.getValue("HEADLESS");
    public static final String OVERRIDE_REPORTS = PropertiesHelpers.getValue("OVERRIDE_REPORTS");
    public static final String OPEN_REPORTS_AFTER_EXECUTION = PropertiesHelpers.getValue("OPEN_REPORTS_AFTER_EXECUTION");
    public static final String SEND_EMAIL_TO_USERS = PropertiesHelpers.getValue("SEND_EMAIL_TO_USERS");
    public static final String SCREENSHOT_PASSED_STEPS = PropertiesHelpers.getValue("SCREENSHOT_PASSED_STEPS");
    public static final String SCREENSHOT_FAILED_STEPS = PropertiesHelpers.getValue("SCREENSHOT_FAILED_STEPS");
    public static final String SCREENSHOT_SKIPPED_STEPS = PropertiesHelpers.getValue("SCREENSHOT_SKIPPED_STEPS");
    public static final String SCREENSHOT_ALL_STEPS = PropertiesHelpers.getValue("SCREENSHOT_ALL_STEPS");
    public static final String ZIP_FOLDER = PropertiesHelpers.getValue("ZIP_FOLDER");
    public static final String ZIP_FOLDER_PATH = PropertiesHelpers.getValue("ZIP_FOLDER_PATH");
    public static final String ZIP_FOLDER_NAME = PropertiesHelpers.getValue("ZIP_FOLDER_NAME");
    public static final String VIDEO_RECORD = PropertiesHelpers.getValue("VIDEO_RECORD");

    public static final String LOCATE = PropertiesHelpers.getValue("LOCATE");

    public static final int WAIT_DEFAULT = Integer.parseInt(PropertiesHelpers.getValue("WAIT_DEFAULT"));
    public static final int WAIT_IMPLICIT = Integer.parseInt(PropertiesHelpers.getValue("WAIT_IMPLICIT"));
    public static final int WAIT_EXPLICIT = Integer.parseInt(PropertiesHelpers.getValue("WAIT_EXPLICIT"));
    public static final int WAIT_PAGE_LOADED = Integer.parseInt(PropertiesHelpers.getValue("WAIT_PAGE_LOADED"));
    public static final int WAIT_SLEEP_STEP = Integer.parseInt(PropertiesHelpers.getValue("WAIT_SLEEP_STEP"));
    public static final String ACTIVE_PAGE_LOADED = PropertiesHelpers.getValue("ACTIVE_PAGE_LOADED");

    public static final String EXTENT_REPORT_FOLDER_PATH = PROJECT_PATH + EXTENT_REPORT_FOLDER;
    public static final String EXTENT_REPORT_FILE_NAME = EXTENT_REPORT_NAME + ".html";
    public static String EXTENT_REPORT_FILE_PATH = EXTENT_REPORT_FOLDER_PATH + File.separator + EXTENT_REPORT_FILE_NAME;

    //Zip file for Report folder
    public static final String ZIPPED_EXTENT_REPORTS_FOLDER = EXTENT_REPORT_FOLDER + ".zip";

    public static final String YES = "yes";
    public static final String NO = "no";

    public static final String BOLD_START = "<b>";
    public static final String BOLD_END = "</b>";

    /* ICONS - START */

    public static final String ICON_SMILEY_PASS = "<i class='fa fa-smile-o' style='font-size:24px'></i>";
    public static final String ICON_SMILEY_SKIP = "<i class=\"fas fa-frown-open\"></i>";
    public static final String ICON_SMILEY_FAIL = "<i class='fa fa-frown-o' style='font-size:24px'></i>";

    public static final String ICON_OS_WINDOWS = "<i class='fa fa-windows' ></i>";
    public static final String ICON_OS_MAC = "<i class='fa fa-apple' ></i>";
    public static final String ICON_OS_LINUX = "<i class='fa fa-linux' ></i>";

    public static final String ICON_BROWSER_OPERA = "<i class=\"fa fa-opera\" aria-hidden=\"true\"></i>";
    public static final String ICON_BROWSER_EDGE = "<i class=\"fa fa-edge\" aria-hidden=\"true\"></i>";
    public static final String ICON_BROWSER_CHROME = "<i class=\"fa fa-chrome\" aria-hidden=\"true\"></i>";
    public static final String ICON_BROWSER_FIREFOX = "<i class=\"fa fa-firefox\" aria-hidden=\"true\"></i>";
    public static final String ICON_BROWSER_SAFARI = "<i class=\"fa fa-safari\" aria-hidden=\"true\"></i>";

    public static final String ICON_Navigate_Right = "<i class='fa fa-arrow-circle-right' ></i>";
    public static final String ICON_LAPTOP = "<i class='fa fa-laptop' style='font-size:18px'></i>";
    public static final String ICON_BUG = "<i class='fa fa-bug' ></i>";
    /* style="text-align:center;" */

    public static final String ICON_SOCIAL_GITHUB_PAGE_URL = "https://anhtester.com/";
    public static final String ICON_SOCIAL_LINKEDIN_URL = "https://www.linkedin.com/in/anhtester/";
    public static final String ICON_SOCIAL_GITHUB_URL = "https://github.com/anhtester";
    public static final String ICON_SOCIAL_LINKEDIN = "<a href='" + ICON_SOCIAL_LINKEDIN_URL
            + "'><i class='fa fa-linkedin-square' style='font-size:24px'></i></a>";
    public static final String ICON_SOCIAL_GITHUB = "<a href='" + ICON_SOCIAL_GITHUB_URL
            + "'><i class='fa fa-github-square' style='font-size:24px'></i></a>";

    public static final String ICON_CAMERA = "<i class=\"fa fa-camera\" aria-hidden=\"true\"></i>";

    public static final String ICON_BROWSER_PREFIX = "<i class=\"fa fa-";
    public static final String ICON_BROWSER_SUFFIX = "\" aria-hidden=\"true\"></i>";
    /* ICONS - END */



     // Single user Locators

    public static final String BILLINGPAGE_BILLING_INFORMATION_LABEL = PropertiesHelpers.getValue("BILLINGPAGE_BILLING_INFORMATION_LABEL");
	public static final String BILLINGPAGE_CART_DETAILS_LABEL = PropertiesHelpers.getValue("BILLINGPAGE_CART_DETAILS_LABEL");

	public static final String BILLINGPAGE_HANDSON_KIT_LABEL01 = PropertiesHelpers.getValue("BILLINGPAGE_HANDSON_KIT_LABEL01");
	public static final String BILLINGPAGE_HANDSON_TRAINING_TEXT01 = PropertiesHelpers.getValue("BILLINGPAGE_HANDSON_TRAINING_TEXT01");

	public static final String BILLINGPAGE_FIRSTNAME_INPUT = PropertiesHelpers.getValue("BILLINGPAGE_FIRSTNAME_INPUT");
	public static final String BILLINGPAGE_LASTNAME_INPUT = PropertiesHelpers.getValue("BILLINGPAGE_LASTNAME_INPUT");
	public static final String BILLINGPAGE_ADDRESS_INPUT = PropertiesHelpers.getValue("BILLINGPAGE_ADDRESS_INPUT");
	public static final String BILLINGPAGE_CITY_INPUT = PropertiesHelpers.getValue("BILLINGPAGE_CITY_INPUT");
	public static final String BILLINGPAGE_STATE_DROPDOWN = PropertiesHelpers.getValue("BILLINGPAGE_STATE_DROPDOWN");
	public static final String BILLINGPAGE_ZIPCODE_INPUT = PropertiesHelpers.getValue("BILLINGPAGE_ZIPCODE_INPUT");
	public static final String BILLINGPAGE_COUNTRY_DROPDOWN = PropertiesHelpers.getValue("BILLINGPAGE_COUNTRY_DROPDOWN");

	public static final String BILLINGPAGE_SAME_AS_BILLING_CHECKBOX = PropertiesHelpers.getValue("BILLINGPAGE_SAME_AS_BILLING_CHECKBOX");
	public static final String BILLINGPAGE_SUBMIT_BILLING_BUTTON = PropertiesHelpers.getValue("BILLINGPAGE_SUBMIT_BILLING_BUTTON");

	public static final String BILLINGPAGE_HANDSON_KIT_LABEL = PropertiesHelpers.getValue("BILLINGPAGE_HANDSON_KIT_LABEL");
	public static final String BILLINGPAGE_HANDSON_TIME_DROPDOWN = PropertiesHelpers.getValue("BILLINGPAGE_HANDSON_TIME_DROPDOWN");
	public static final String BILLINGPAGE_HANDSON_PURCHASE_BUTTON = PropertiesHelpers.getValue("BILLINGPAGE_HANDSON_PURCHASE_BUTTON");

	public static final String BILLINGPAGE_CALENDAR_MONTH_LABEL = PropertiesHelpers.getValue("BILLINGPAGE_CALENDAR_MONTH_LABEL");
	public static final String BILLINGPAGE_CALENDAR_YEAR_LABEL = PropertiesHelpers.getValue("BILLINGPAGE_CALENDAR_YEAR_LABEL");
	public static final String BILLINGPAGE_CALENDAR_NEXT_BUTTON = PropertiesHelpers.getValue("BILLINGPAGE_CALENDAR_NEXT_BUTTON");
	public static final String BILLINGPAGE_INFORMATION_TEXT = PropertiesHelpers.getValue("BILLINGPAGE_INFORMATION_TEXT");
	public static final String BILLINGPAGE_CARTDETAILS_TEXT = PropertiesHelpers.getValue("BILLINGPAGE_CARTDETAILS_TEXT");
	public static final String BILLINGPAGE_HANDSON_TRAINING_TEXT = PropertiesHelpers.getValue("BILLINGPAGE_HANDSON_TRAINING_TEXT");
	public static final String BILLINGPAGE_CALENDAR_FIRSTDATE = PropertiesHelpers.getValue("BILLINGPAGE_CALENDAR_FIRSTDATE");

	public static final String COURSE_PAGE_TITLE = PropertiesHelpers.getValue("COURSE_PAGE_TITLE");
	public static final String THANK_YOU_MESSAGE = PropertiesHelpers.getValue("THANK_YOU_MESSAGE");
	public static final String CART_PAGE_TITLE = PropertiesHelpers.getValue("CART_PAGE_TITLE");
	public static final String CHECKOUT_PAGE_TITLE = PropertiesHelpers.getValue("CHECKOUT_PAGE_TITLE");
	public static final String SELECT_COURSE = PropertiesHelpers.getValue("SELECT_COURSE");
	public static final String HANDSON_KIT = PropertiesHelpers.getValue("HANDSON_KIT");
	public static final String ALL_COURSES_BUTTON = PropertiesHelpers.getValue("ALL_COURSES_BUTTON");
	public static final String CHECKOUT_BUTTON = PropertiesHelpers.getValue("CHECKOUT_BUTTON");
	public static final String SEARCH_INPUT = PropertiesHelpers.getValue("SEARCH_INPUT");
	public static final String SEARCH_BUTTON = PropertiesHelpers.getValue("SEARCH_BUTTON");
	public static final String COURSE_ADD_TO_CART_XPATH = PropertiesHelpers.getValue("COURSE_ADD_TO_CART_XPATH");
	public static final String CLOSE_CART_BUTTON = PropertiesHelpers.getValue("CLOSE_CART_BUTTON");
	public static final String STORE_ITEM = PropertiesHelpers.getValue("STORE_ITEM");
	public static final String STORE_ITEM_TITLE = PropertiesHelpers.getValue("STORE_ITEM_TITLE");
	public static final String ADD_TO_CART_BY_PRODUCT = PropertiesHelpers.getValue("ADD_TO_CART_BY_PRODUCT");
	public static final String COURSE_DROPDOWN_BY_PRODUCT = PropertiesHelpers.getValue("COURSE_DROPDOWN_BY_PRODUCT");
	public static final String QUANTITY_DROPDOWN_BY_PRODUCT = PropertiesHelpers.getValue("QUANTITY_DROPDOWN_BY_PRODUCT");
	
	public static final String CE_CERTIFICATE_TITLE = PropertiesHelpers.getValue("CE_CERTIFICATE_TITLE");
	public static final String CE_CERTIFICATE_ADD_TO_CART = PropertiesHelpers.getValue("CE_CERTIFICATE_ADD_TO_CART");
	public static final String CE_CERTIFICATE_QUANTITY_DROPDOWN = PropertiesHelpers.getValue("CE_CERTIFICATE_QUANTITY_DROPDOWN");
	public static final String CE_CERTIFICATE_COURSE_DROPDOWN = PropertiesHelpers.getValue("CE_CERTIFICATE_COURSE_DROPDOWN");
	public static final String LOGIN_USERNAME_INPUT = PropertiesHelpers.getValue("LOGIN_USERNAME_INPUT");
	public static final String LOGIN_PASSWORD_INPUT = PropertiesHelpers.getValue("LOGIN_PASSWORD_INPUT");
	public static final String LOGIN_BUTTON = PropertiesHelpers.getValue("LOGIN_BUTTON");
	public static final String REGISTER_LINK = PropertiesHelpers.getValue("REGISTER_LINK");
	public static final String LOGIN_PAGE_TITLE = PropertiesHelpers.getValue("LOGIN_PAGE_TITLE");
	public static final String LOGIN_ERROR_MESSAGE = PropertiesHelpers.getValue("LOGIN_ERROR_MESSAGE");
	public static final String RESET_PASSWORD_LINK = PropertiesHelpers.getValue("RESET_PASSWORD_LINK");
	public static final String FIELD_OF_STUDY_TAB = PropertiesHelpers.getValue("FIELD_OF_STUDY_TAB");
	public static final String FIELD_OF_STUDY_EXPECTED_TEXT = PropertiesHelpers.getValue("FIELD_OF_STUDY_EXPECTED_TEXT");

	public static final String HEALTHCARE_PROVIDER_TAB = PropertiesHelpers.getValue("HEALTHCARE_PROVIDER_TAB");
	public static final String HEALTHCARE_PROVIDER_EXPECTED_TEXT = PropertiesHelpers.getValue("HEALTHCARE_PROVIDER_EXPECTED_TEXT");

	public static final String HEALTHCARE_PROVIDER_DYNAMIC_LINK = PropertiesHelpers.getValue("HEALTHCARE_PROVIDER_DYNAMIC_LINK");
	public static final String DASHBOARD_PAGE_TITLE = PropertiesHelpers.getValue("DASHBOARD_PAGE_TITLE");
	public static final String CONTINUOUS_EDUCATION_TITLE = PropertiesHelpers.getValue("CONTINUOUS_EDUCATION_TITLE");
	public static final String PURCHASED_COURSE_TITLE = PropertiesHelpers.getValue("PURCHASED_COURSE_TITLE");
	public static final String CART_INFO_TITLE = PropertiesHelpers.getValue("CART_INFO_TITLE");
	public static final String STORE_PAGE_TITLE = PropertiesHelpers.getValue("STORE_PAGE_TITLE");
	public static final String HANDKIT_PAGE_TITLE = PropertiesHelpers.getValue("HANDKIT_PAGE_TITLE");
	public static final String DASHBOARD_PAGE_HEADING = PropertiesHelpers.getValue("DASHBOARD_PAGE_HEADING");
	
	public static final String DASH_CPR_COURSE_ONLY_LINK = PropertiesHelpers.getValue("DASH_CPR_COURSE_ONLY_LINK");
	public static final String DASH_RADIO_AMA = PropertiesHelpers.getValue("DASH_RADIO_AMA");
	public static final String DASH_STRONGLY_AGREE_RADIOS = PropertiesHelpers.getValue("DASH_STRONGLY_AGREE_RADIOS");
	public static final String DASH_PRACTICE_BEHAVIOR_OPTION = PropertiesHelpers.getValue("DASH_PRACTICE_BEHAVIOR_OPTION");
	public static final String DASH_CONFIDENCE_LEVEL_VERY_CONFIDENT = PropertiesHelpers.getValue("DASH_CONFIDENCE_LEVEL_VERY_CONFIDENT");
	public static final String DASH_BARRIERS_TIME_CONSTRAINTS = PropertiesHelpers.getValue("DASH_BARRIERS_TIME_CONSTRAINTS");
	public static final String DASH_BARRIERS_SYSTEM_CONSTRAINTS = PropertiesHelpers.getValue("DASH_BARRIERS_SYSTEM_CONSTRAINTS");
	public static final String DASH_FAIR_BALANCED_CONTENT_YES = PropertiesHelpers.getValue("DASH_FAIR_BALANCED_CONTENT_YES");
	public static final String DASH_EVALUATION_SUBMIT_BUTTON = PropertiesHelpers.getValue("DASH_EVALUATION_SUBMIT_BUTTON");
	public static final String DASH_TAKE_QUIZ_BUTTON = PropertiesHelpers.getValue("DASH_TAKE_QUIZ_BUTTON");

	public static final String DASH_MY_ENROLLED_COURSES_LABEL = PropertiesHelpers.getValue("DASH_MY_ENROLLED_COURSES_LABEL");
	public static final String DASH_COURSE_MENU_TITLE = PropertiesHelpers.getValue("DASH_COURSE_MENU_TITLE");
	public static final String DASH_COURSE_CHAPTERS_CONTAINER = PropertiesHelpers.getValue("DASH_COURSE_CHAPTERS_CONTAINER");
	public static final String DASH_COURSE_CHAPTER_LINKS = PropertiesHelpers.getValue("DASH_COURSE_CHAPTER_LINKS");
	public static final String DASH_LEARNTASTIC_CLOSE_BUTTON = PropertiesHelpers.getValue("DASH_LEARNTASTIC_CLOSE_BUTTON");
	public static final String DASH_VIEW_COURSE_BUTTON = PropertiesHelpers.getValue("DASH_VIEW_COURSE_BUTTON");
	public static final String DASH_TAKE_QUIZ_LINK = PropertiesHelpers.getValue("DASH_TAKE_QUIZ_LINK");
	public static final String DASH_MENU_HEADER = PropertiesHelpers.getValue("DASH_MENU_HEADER");
	public static final String DASH_OK_BUTTON = PropertiesHelpers.getValue("DASH_OK_BUTTON");


	public static final String STORE_PAGE_SECTION = PropertiesHelpers.getValue("STORE_PAGE_SECTION");
	public static final String STORE_PAGE_SECTION_TEXT = PropertiesHelpers.getValue("STORE_PAGE_SECTION_TEXT");
	public static final String CART_LIGHTBOX = PropertiesHelpers.getValue("CART_LIGHTBOX");

	public static final String COURSE_TAB = PropertiesHelpers.getValue("COURSE_TAB");
	public static final String COURSE_TAB_EXPECTED = PropertiesHelpers.getValue("COURSE_TAB_EXPECTED");
	
	public static final String COURSE_TAB01 = PropertiesHelpers.getValue("COURSE_TAB01");
	public static final String COURSE_TAB_EXPECTED01 = PropertiesHelpers.getValue("COURSE_TAB_EXPECTED01");
	
	public static final String COURSE_TAB02 = PropertiesHelpers.getValue("COURSE_TAB02");
	public static final String COURSE_TAB_EXPECTED02 = PropertiesHelpers.getValue("COURSE_TAB_EXPECTED02");
	
	public static final String DASHBOARD_COURSE_PAGE_TITLE = PropertiesHelpers.getValue("DASHBOARD_COURSE_PAGE_TITLE");

	public static final String SINGLE_COURSE_TAB = PropertiesHelpers.getValue("SINGLE_COURSE_TAB");
	public static final String SINGLE_COURSE_TAB_EXPECTED = PropertiesHelpers.getValue("SINGLE_COURSE_TAB_EXPECTED");
	public static final String BLOODBORNE_COURSE_LINK = PropertiesHelpers.getValue("BLOODBORNE_COURSE_LINK");
	
	public static final String SELECT_COURSE_DYNAMIC = PropertiesHelpers.getValue("SELECT_COURSE_DYNAMIC");

	public static final String PROCEED_TO_CHECKOUT = PropertiesHelpers.getValue("PROCEED_TO_CHECKOUT");
	public static final String PROCEED_TO_CHECKOUT_CARDPAGE = PropertiesHelpers.getValue("PROCEED_TO_CHECKOUT_CARDPAGE");
	public static final String PROCEED_TO_CHECKOUT_CARDPAGE2 = PropertiesHelpers.getValue("PROCEED_TO_CHECKOUT_CARDPAGE2");
	public static final String PAY_NOW_BUTTON = PropertiesHelpers.getValue("PAY_NOW_BUTTON");
	public static final String PROCEED_TO_CHECKOUT_CARD = PropertiesHelpers.getValue("PROCEED_TO_CHECKOUT_CARD");

	public static final String LIFETIME_ACCEPT = PropertiesHelpers.getValue("LIFETIME_ACCEPT");
	public static final String HANDSON_ACCEPT = PropertiesHelpers.getValue("HANDSON_ACCEPT");
	public static final String CONTINUE_BUTTON = PropertiesHelpers.getValue("CONTINUE_BUTTON");
	public static final String STORE_BUTTON = PropertiesHelpers.getValue("STORE_BUTTON");
	public static final String CLOSE_BTN = PropertiesHelpers.getValue("CLOSE_BTN");
	public static final String START_NOW = PropertiesHelpers.getValue("START_NOW");

	public static final String THANK_YOU_URL_KEYWORD = PropertiesHelpers.getValue("THANK_YOU_URL_KEYWORD");
	public static final String CONGRATS_MESSAGE = PropertiesHelpers.getValue("CONGRATS_MESSAGE");
	public static final String CONGRATS_TEXT = PropertiesHelpers.getValue("CONGRATS_TEXT");

	public static final String THANKS_FOR_ORDER_MSG = PropertiesHelpers.getValue("THANKS_FOR_ORDER_MSG");

	public static final String CE_CERTIFICATE_TEXT = PropertiesHelpers.getValue("CE_CERTIFICATE_TEXT");
	public static final String CE_COURSE_DROPDOWN = PropertiesHelpers.getValue("CE_COURSE_DROPDOWN");
	public static final String CE_COURSE_NAME = PropertiesHelpers.getValue("CE_COURSE_NAME");
	public static final String CE_QUANTITY_DROPDOWN = PropertiesHelpers.getValue("CE_QUANTITY_DROPDOWN");
	public static final String CE_QUANTITY = PropertiesHelpers.getValue("CE_QUANTITY");
	public static final String CE_ADD_TO_CART = PropertiesHelpers.getValue("CE_ADD_TO_CART");

    //	public static final String SEARCH_BUTTON = PropertiesHelpers.getValue("SEARCH_BUTTON");
    //	public static final String SEARCH_INPUT = PropertiesHelpers.getValue("SEARCH_INPUT");
	public static final String SEARCH_COURSE_TITLE = PropertiesHelpers.getValue("SEARCH_COURSE_TITLE");

	//TC NO:17
	public static final String PUPUP_CATEGORY = PropertiesHelpers.getValue("PUPUP_CATEGORY");
	public static final String POPUP_HEALTHCARE = PropertiesHelpers.getValue("POPUP_HEALTHCARE");
	public static final String POPUP_SAVE_BUTTON = PropertiesHelpers.getValue("POPUP_SAVE_BUTTON");
	public static final String COURSE_CATALOG = PropertiesHelpers.getValue("COURSE_CATALOG");
	
	// TC NO: 20
	public static final String DOWNLOAD_WALLET_CARD_BUTTON = PropertiesHelpers.getValue("DOWNLOAD_WALLET_CARD_BUTTON");
	
	public static final String DASH_MORE_SPAN = PropertiesHelpers.getValue("DASH_MORE_SPAN");
	public static final String DASH_PURCHASE_CE_CERT_LINK = PropertiesHelpers.getValue("DASH_PURCHASE_CE_CERT_LINK");
	

	// STUDENT PROFILE
	public static final String CPR_EMAIL_ADDRESS = PropertiesHelpers.getValue("CPR_EMAIL_ADDRESS");
	public static final String CPR_PHONE_NUMBER = PropertiesHelpers.getValue("CPR_PHONE_NUMBER");
	public static final String CPR_MAILING_ADDRESS = PropertiesHelpers.getValue("CPR_MAILING_ADDRESS");
	public static final String CPR_MAILING_CITY = PropertiesHelpers.getValue("CPR_MAILING_CITY");
	public static final String CPR_MAILING_STATE = PropertiesHelpers.getValue("CPR_MAILING_STATE");
	public static final String CPR_MAILING_ZIPCODE = PropertiesHelpers.getValue("CPR_MAILING_ZIPCODE");
	public static final String CPR_SAVE_BUTTON_MAILING = PropertiesHelpers.getValue("CPR_SAVE_BUTTON_MAILING");

	public static final String CPR_CURRENT_PASSWORD = PropertiesHelpers.getValue("CPR_CURRENT_PASSWORD");
	public static final String CPR_NEW_PASSWORD = PropertiesHelpers.getValue("CPR_NEW_PASSWORD");
	public static final String CPR_CONFIRM_PASSWORD = PropertiesHelpers.getValue("CPR_CONFIRM_PASSWORD");
	public static final String CPR_SAVE_BUTTON_PASSWORD = PropertiesHelpers.getValue("CPR_SAVE_BUTTON_PASSWORD");
	public static final String CPR_PASSWORD_UPDATE_VALIDATION = PropertiesHelpers.getValue("CPR_PASSWORD_UPDATE_VALIDATION");
	public static final String CPR_COURSE_MENU_TITLE = PropertiesHelpers.getValue("CPR_COURSE_MENU_TITLE");
   
	public static final String CPR_DASHBOARD = PropertiesHelpers.getValue("CPR_DASHBOARD");
    public static final String CPR_VIEW_COURSE_BUTTON = PropertiesHelpers.getValue("CPR_VIEW_COURSE_BUTTON");
    public static final String CPR_COURSE_HEADING_VIA_SELECTED_BY_GROUPCODE = PropertiesHelpers.getValue("CPR_COURSE_HEADING_VIA_SELECTED_BY_GROUPCODE");
    public static final String CPR_AUTH_CODE_INPUT = PropertiesHelpers.getValue("CPR_AUTH_CODE_INPUT");
    
    public static final String LOGOUT_BUTTON = PropertiesHelpers.getValue("LOGOUT_BUTTON");
    public static final String HOME_PAGE_TITLE = PropertiesHelpers.getValue("HOME_PAGE_TITLE");
    
    //REGISTRATION PAGE LOCATORS
	public static final String DASHBOARD_PAGE_TITLE_GROUP_CODE = PropertiesHelpers.getValue("DASHBOARD_PAGE_TITLE_GROUP_CODE");

    // Page Titles
    public static final String REGISTER_PAGE_TITLE = PropertiesHelpers.getValue("REGISTER_PAGE_TITLE");
    public static final String TAKEQUIZ_PAGE_TITLE = PropertiesHelpers.getValue("TAKEQUIZ_PAGE_TITLE");

    // Error Messages
    public static final String FIRST_NAME_ERROR = PropertiesHelpers.getValue("FIRST_NAME_ERROR");
    public static final String RESET_PASSWORD_FAILURE_MSG = PropertiesHelpers.getValue("RESET_PASSWORD_FAILURE_MSG");

    // Buttons
    public static final String REGISTER_NOW_BUTTON = PropertiesHelpers.getValue("REGISTER_NOW_BUTTON");
    public static final String STORE_BUTTON_XPATH = PropertiesHelpers.getValue("STORE_BUTTON_XPATH");
    public static final String VIEW_CART_CONTENT_XPATH = PropertiesHelpers.getValue("VIEW_CART_CONTENT_XPATH");
    public static final String SAVE_BUTTON_XPATH = PropertiesHelpers.getValue("SAVE_BUTTON_XPATH");
    public static final String THE_SAVE_BUTTON_XPATH = PropertiesHelpers.getValue("THE_SAVE_BUTTON_XPATH");
    public static final String SUBMIT_ORDER_XPATH = PropertiesHelpers.getValue("SUBMIT_ORDER_XPATH");


    // Payment locators
    public static final String PAYMENT_EXPIRATIONDATE = PropertiesHelpers.getValue("PAYMENT_EXPIRATIONDATE");
    public static final String PAYMENT_EXPIRATIONYEAR = PropertiesHelpers.getValue("PAYMENT_EXPIRATIONYEAR");
    public static final String PAYMENT_CVV = PropertiesHelpers.getValue("PAYMENT_CVV");
    public static final String PAYMENT_ZIP = PropertiesHelpers.getValue("PAYMENT_ZIP");

    public static final String PAYMENT_CARD_TYPE_DROPDOWN = PropertiesHelpers.getValue("PAYMENT_CARD_TYPE_DROPDOWN");
    public static final String PAYMENT_CARD_NAME_FIELD = PropertiesHelpers.getValue("PAYMENT_CARD_NAME_FIELD");
    public static final String PAYMENT_BILLING_ADDRESS_FIELD = PropertiesHelpers.getValue("PAYMENT_BILLING_ADDRESS_FIELD");
    public static final String PAYMENT_BILLING_ADDRESS_PLUS_BTN = PropertiesHelpers.getValue("PAYMENT_BILLING_ADDRESS_PLUS_BTN");
    public static final String PAYMENT_BILLING_CITY_FIELD = PropertiesHelpers.getValue("PAYMENT_BILLING_CITY_FIELD");
    public static final String PAYMENT_BILLING_STATE_DROPDOWN = PropertiesHelpers.getValue("PAYMENT_BILLING_STATE_DROPDOWN");
    public static final String PAYMENT_BILLING_ZIP_FIELD = PropertiesHelpers.getValue("PAYMENT_BILLING_ZIP_FIELD");
    public static final String PAYMENT_EXPIRATION_MONTH_DROPDOWN = PropertiesHelpers.getValue("PAYMENT_EXPIRATION_MONTH_DROPDOWN");
    public static final String PAYMENT_EXPIRATION_YEAR_DROPDOWN = PropertiesHelpers.getValue("PAYMENT_EXPIRATION_YEAR_DROPDOWN");
    public static final String PAYMENT_CARD_NUMBER_ID = PropertiesHelpers.getValue("PAYMENT_CARD_NUMBER_ID");
    public static final String PAYMENT_CARD_CVV_SELECTOR = PropertiesHelpers.getValue("PAYMENT_CARD_CVV_SELECTOR");
    public static final String PAYMENT_CARD_NAME = PropertiesHelpers.getValue("PAYMENT_CARD_NAME");
    public static final String PAYMENT_CONTINUE_BUTTON = PropertiesHelpers.getValue("PAYMENT_CONTINUE_BUTTON");
    
    
    
    // Input Fields
    public static final String FIRST_NAME_FIELD = PropertiesHelpers.getValue("FIRST_NAME_FIELD");
    public static final String LAST_NAME_FIELD = PropertiesHelpers.getValue("LAST_NAME_FIELD");
    public static final String PHONE_NUMBER_FIELD = PropertiesHelpers.getValue("PHONE_NUMBER_FIELD");
    public static final String EMAIL_ADDRESS_FIELD = PropertiesHelpers.getValue("EMAIL_ADDRESS_FIELD");
    public static final String USERNAME_FIELD = PropertiesHelpers.getValue("USERNAME_FIELD");
    public static final String PASSWORD_FIELD = PropertiesHelpers.getValue("PASSWORD_FIELD");
    public static final String CONFIRM_PASSWORD_FIELD = PropertiesHelpers.getValue("CONFIRM_PASSWORD_FIELD");
    public static final String AUTH_CODE_FIELD = PropertiesHelpers.getValue("AUTH_CODE_FIELD");
    public static final String FIRST_NAME = PropertiesHelpers.getValue("FIRST_NAME");
    public static final String ENTER_FIRST_NAME = PropertiesHelpers.getValue("ENTER_FIRST_NAME");
    public static final String REGISTER_BUTTON = PropertiesHelpers.getValue("REGISTER_BUTTON");
    public static final String ADD_MANUAL_BUTTON = PropertiesHelpers.getValue("ADD_MANUAL_BUTTON");
    public static final String ADD_MANUAL = PropertiesHelpers.getValue("ADD_MANUAL");
    public static final String FORM = PropertiesHelpers.getValue("FORM");
    public static final String BILLING_ADDRESS_PLUS_BTN = PropertiesHelpers.getValue("BILLING_ADDRESS_PLUS_BTN");
    public static final String GET_ELEMENT_BYID_FIRSTNAME = PropertiesHelpers.getValue("GET_ELEMENT_BYID_FIRSTNAME");
    public static final String GET_ELEMENT_BY_CARDNUMBER = PropertiesHelpers.getValue("GET_ELEMENT_BY_CARDNUMBER");
    public static final String SHIPPING_ADDRESS_PLUSBTN = PropertiesHelpers.getValue("SHIPPING_ADDRESS_PLUSBTN");
    public static final String ADDRESS = PropertiesHelpers.getValue("ADDRESS");
    public static final String CPR_GROUP_CODE = PropertiesHelpers.getValue("CPR_GROUP_CODE");
    
    public static final String CHANGE_BUTTON = PropertiesHelpers.getValue("CHANGE_BUTTON");
    public static final String CC_CVV = PropertiesHelpers.getValue("CC_CVV");
    public static final String CARD_NUMBER = PropertiesHelpers.getValue("CARD_NUMBER");
  
    public static final String ZIP = PropertiesHelpers.getValue("ZIP");
    // Payment Fields
    public static final String CARD_TYPE_DROPDOWN = PropertiesHelpers.getValue("CARD_TYPE_DROPDOWN");
    public static final String CARD_NAME_FIELD = PropertiesHelpers.getValue("CARD_NAME_FIELD");
    public static final String BILLING_ADDRESS_FIELD = PropertiesHelpers.getValue("BILLING_ADDRESS_FIELD");
    public static final String BILLING_CITY_FIELD = PropertiesHelpers.getValue("BILLING_CITY_FIELD");
    public static final String BILLING_STATE_DROPDOWN = PropertiesHelpers.getValue("BILLING_STATE_DROPDOWN");
    public static final String BILLING_ZIP_FIELD = PropertiesHelpers.getValue("BILLING_ZIP_FIELD");
    public static final String CARD_NUMBER_FIELD = PropertiesHelpers.getValue("CARD_NUMBER_FIELD");
    public static final String CARD_CVV_FIELD = PropertiesHelpers.getValue("CARD_CVV_FIELD");
    public static final String EXPIRATION_MONTH_DROPDOWN = PropertiesHelpers.getValue("EXPIRATION_MONTH_DROPDOWN");
    public static final String EXPIRATION_YEAR_DROPDOWN = PropertiesHelpers.getValue("EXPIRATION_YEAR_DROPDOWN");

    // Shipping Fields
    public static final String SHIPPING_COMPANY_FIELD = PropertiesHelpers.getValue("SHIPPING_COMPANY_FIELD");
    public static final String SHIPPING_FIRST_NAME_FIELD = PropertiesHelpers.getValue("SHIPPING_FIRST_NAME_FIELD");
    public static final String SHIPPING_LAST_NAME_FIELD = PropertiesHelpers.getValue("SHIPPING_LAST_NAME_FIELD");
    public static final String SHIPPING_ADDRESS_FIELD = PropertiesHelpers.getValue("SHIPPING_ADDRESS_FIELD");
    public static final String SHIPPING_CITY_FIELD = PropertiesHelpers.getValue("SHIPPING_CITY_FIELD");
    public static final String SHIPPING_STATE_DROPDOWN = PropertiesHelpers.getValue("SHIPPING_STATE_DROPDOWN");
    public static final String SHIPPING_ZIP_FIELD = PropertiesHelpers.getValue("SHIPPING_ZIP_FIELD");
    
    
    

	// =====================
	// RESETPASSWORD Page Locators
	// =====================
	public static final String RESET_PASSWORD_EMAIL = PropertiesHelpers.getValue("RESET_PASSWORD_EMAIL");
	public static final String SEND_INSTRUCTION = PropertiesHelpers.getValue("SEND_INSTRUCTION");
	public static final String RESET_PASSWORD_SUCCESS_MSG = PropertiesHelpers.getValue("RESET_PASSWORD_SUCCESS_MSG");
	public static final String RESET_PASSWORD_PAGE_VALIDATION = PropertiesHelpers
			.getValue("RESET_PASSWORD_PAGE_VALIDATION");
	public static final String FORGOT_YOUR_PASSWORD = PropertiesHelpers.getValue("FORGOT_YOUR_PASSWORD");
	// =====================
	// Choose Profession Page Locators
	// =====================
	public static final String PLEASE_CHOOSE_YOUR_PROFESSION = PropertiesHelpers.getValue("PLEASE_CHOOSE_YOUR_PROFESSION");
	public static final String PLEASE_CHOOSE_YOUR_PROFESSION_TEXT = PropertiesHelpers.getValue("PLEASE_CHOOSE_YOUR_PROFESSION_TEXT");
	public static final String CHOOSE_PROFESSION = PropertiesHelpers.getValue("CHOOSE_PROFESSION");
	

	// =====================
	// Payment Page Locators
	// =====================

	
	
	
	public static final String PAYMENTPAGE_HEADER = PropertiesHelpers.getValue("PAYMENTPAGE_HEADER");
	public static final String CHECKOUTPAGE_HEADER = PropertiesHelpers.getValue("CHECKOUTPAGE_HEADER");
	public static final String DOWNLOADCARD_BUTTON = PropertiesHelpers.getValue("DOWNLOADCARD_BUTTON");
	public static final String NEXT_LINK = PropertiesHelpers.getValue("NEXT_LINK");
	public static final String NAMEONCARD_INPUT = PropertiesHelpers.getValue("NAMEONCARD_INPUT");
	public static final String CREDITCARDNUMBER_INPUT = PropertiesHelpers.getValue("CREDITCARDNUMBER_INPUT");
	public static final String EXPIRATIONMONTH_INPUT = PropertiesHelpers.getValue("EXPIRATIONMONTH_INPUT");
	public static final String EXPIRATIONYEAR_INPUT = PropertiesHelpers.getValue("EXPIRATIONYEAR_INPUT");
	public static final String CVV_INPUT = PropertiesHelpers.getValue("CVV_INPUT");

	public static final String IFRAME_SECUREPAYMENT = PropertiesHelpers.getValue("IFRAME_SECUREPAYMENT");
	public static final String CARDNUMBER_INPUT = PropertiesHelpers.getValue("CARDNUMBER_INPUT");
	public static final String EXPIRYDATE_INPUT = PropertiesHelpers.getValue("EXPIRYDATE_INPUT");
	public static final String CVC_INPUT = PropertiesHelpers.getValue("CVC_INPUT");

	public static final String COUNTRY_DROPDOWN = PropertiesHelpers.getValue("COUNTRY_DROPDOWN");

	public static final String COUPON_SUCCESS = PropertiesHelpers.getValue("COUPON_SUCCESS");
	public static final String COUPON_INVALID = PropertiesHelpers.getValue("COUPON_INVALID");

	public static final String THANKYOU_HEADER = PropertiesHelpers.getValue("THANKYOU_HEADER");

	public static final String COUPON_INPUT = PropertiesHelpers.getValue("COUPON_INPUT");
	public static final String COUPON_APPLYBUTTON = PropertiesHelpers.getValue("COUPON_APPLYBUTTON");
	public static final String INVALIDCOUPON_INPUT = PropertiesHelpers.getValue("INVALIDCOUPON_INPUT");

	public static final String NEXT_BUTTON = PropertiesHelpers.getValue("NEXT_BUTTON");

	// =====================
	// Static Text Values
	// =====================
	public static final String PAYMENTPAGE_HEADERTEXT = PropertiesHelpers.getValue("PAYMENTPAGE_HEADERTEXT");
	public static final String CHECKOUTPAGE_HEADERTEXT = PropertiesHelpers.getValue("CHECKOUTPAGE_HEADERTEXT");
	public static final String THANKYOU_HEADERTEXT = PropertiesHelpers.getValue("THANKYOU_HEADERTEXT");
	public static final String COUPON_SUCCESSTEXT = PropertiesHelpers.getValue("COUPON_SUCCESSTEXT");

	public static final String INPUT_RADIO_ANSWER = PropertiesHelpers.getValue("INPUT_RADIO_ANSWER");

	public static final String QUIZ_TAKE_BUTTON = PropertiesHelpers.getValue("QUIZ_TAKE_BUTTON");
	public static final String QUIZ_REATTEMPT_BUTTON = PropertiesHelpers.getValue("QUIZ_REATTEMPT_BUTTON");

	public static final String QUIZ_SUCCESS_MESSAGE = PropertiesHelpers.getValue("QUIZ_SUCCESS_MESSAGE");
	public static final String QUIZ_FAILED_MESSAGE = PropertiesHelpers.getValue("QUIZ_FAILED_MESSAGE");
	public static final String QUIZ_PASS_HEADER = PropertiesHelpers.getValue("QUIZ_PASS_HEADER");
	public static final String QUIZ_CONGRATS_HEADER = PropertiesHelpers.getValue("QUIZ_CONGRATS_HEADER");
	public static final String QUIZ_FAILED_HEADER = PropertiesHelpers.getValue("QUIZ_FAILED_HEADER");
	public static final String QUIZ = PropertiesHelpers.getValue("QUIZ");
	public static final String QUIZ_QUESTION_LIST = PropertiesHelpers.getValue("QUIZ_QUESTION_LIST");
	public static final String QUIZ_NEXT_BUTTON = PropertiesHelpers.getValue("QUIZ_NEXT_BUTTON");
	public static final String QUIZ_SUBMIT_BUTTON = PropertiesHelpers.getValue("QUIZ_SUBMIT_BUTTON");
	public static final String QUIZ_PAGE_TITLE1 = PropertiesHelpers.getValue("QUIZ_PAGE_TITLE1");
	
	public static final String QUIZ_CPR_FIRSTAID_PAGE_TITLE = PropertiesHelpers.getValue("QUIZ_CPR_FIRSTAID_PAGE_TITLE");
	public static final String QUIZ_ALL_COURSE_COMBO_PAGE_TITLE = PropertiesHelpers.getValue("QUIZ_ALL_COURSE_COMBO_PAGE_TITLE");
	public static final String QUIZ_SINGLE_COURSE_PAGE_TITLE = PropertiesHelpers.getValue("QUIZ_SINGLE_COURSE_PAGE_TITLE");

	
	public static final String QUIZ_REGISTER_FIRSTNAME = PropertiesHelpers.getValue("QUIZ_REGISTER_FIRSTNAME");
	public static final String QUIZ_REGISTER_LASTNAME = PropertiesHelpers.getValue("QUIZ_REGISTER_LASTNAME");
	public static final String QUIZ_REGISTER_PHONE = PropertiesHelpers.getValue("QUIZ_REGISTER_PHONE");
	public static final String QUIZ_REGISTER_EMAIL = PropertiesHelpers.getValue("QUIZ_REGISTER_EMAIL");
	public static final String QUIZ_REGISTER_USERNAME = PropertiesHelpers.getValue("QUIZ_REGISTER_USERNAME");
	public static final String QUIZ_REGISTER_PASSWORD = PropertiesHelpers.getValue("QUIZ_REGISTER_PASSWORD");
	public static final String QUIZ_REGISTER_CONFIRMPASSWORD = PropertiesHelpers
			.getValue("QUIZ_REGISTER_CONFIRMPASSWORD");
	public static final String QUIZ_REGISTER_BUTTON = PropertiesHelpers.getValue("QUIZ_REGISTER_BUTTON");

	public static final String QUIZ_PAGE_TITLE = PropertiesHelpers.getValue("QUIZ_PAGE_TITLE");
	public static final String QUIZ_EXPRESS_PAGE_TITLE = PropertiesHelpers.getValue("QUIZ_EXPRESS_PAGE_TITLE");
	public static final String QUIZ_SUCCESS_TEXT = PropertiesHelpers.getValue("QUIZ_SUCCESS_TEXT");
	public static final String QUIZ_FAILED_TEXT = PropertiesHelpers.getValue("QUIZ_FAILED_TEXT");
	public static final String QUIZ_PASS_TEXT = PropertiesHelpers.getValue("QUIZ_PASS_TEXT");
	public static final String QUIZ_CONGRATS_TEXT = PropertiesHelpers.getValue("QUIZ_CONGRATS_TEXT");
	public static final String QUIZ_FAILED_HEADER_TEXT = PropertiesHelpers.getValue("QUIZ_FAILED_HEADER_TEXT");

	//TC No: 27
	
    public static final String CPR_Student_Profile = PropertiesHelpers.getValue("CPR_Student_Profile");
    public static final String CPR_Save_Button_Group_Code = PropertiesHelpers.getValue("CPR_Save_Button_Group_Code");
    public static final String CPR_COURSE_TITLE = PropertiesHelpers.getValue("CPR_COURSE_TITLE");
    public static final String QUIZ_CPR_COURSE_PAGE_TITLE = PropertiesHelpers.getValue("QUIZ_CPR_COURSE_PAGE_TITLE");
    public static final String DOWNLOAD_CERTIFICATE_BUTTON = PropertiesHelpers.getValue("DOWNLOAD_CERTIFICATE_BUTTON");
    
   
	//=== CPR Corporate User ===//
    // Corporate RegistrationPage Locators
   
    public static final String GROUP_BILLING_FIRSTNAME            = PropertiesHelpers.getValue("GROUP_BILLING_FIRSTNAME");
    public static final String GROUP_BILLING_LASTNAME             = PropertiesHelpers.getValue("GROUP_BILLING_LASTNAME");
    public static final String GROUP_BILLING_COMPANY              = PropertiesHelpers.getValue("GROUP_BILLING_COMPANY");
    public static final String GROUP_BILLING_CITY                 = PropertiesHelpers.getValue("GROUP_BILLING_CITY");
    public static final String GROUP_BILLING_STATE_SELECT         = PropertiesHelpers.getValue("GROUP_BILLING_STATE_SELECT");
    public static final String GROUP_BILLING_ZIP                  = PropertiesHelpers.getValue("GROUP_BILLING_ZIP");

    public static final String GROUP_CARD_NAME_ON_CARD            = PropertiesHelpers.getValue("GROUP_CARD_NAME_ON_CARD");
    public static final String GROUP_CARD_IFRAME                  = PropertiesHelpers.getValue("GROUP_CARD_IFRAME");
    public static final String GROUP_CARD_NUMBER                  = PropertiesHelpers.getValue("GROUP_CARD_NUMBER");
    public static final String GROUP_CARD_POSTAL                  = PropertiesHelpers.getValue("GROUP_CARD_POSTAL");
    public static final String GROUP_CARD_CVV                     = PropertiesHelpers.getValue("GROUP_CARD_CVV");

    public static final String GROUP_INPUT_USERNAME_EMAIL_PLACEHOLDER = PropertiesHelpers.getValue("GROUP_INPUT_USERNAME_EMAIL_PLACEHOLDER");
    public static final String GROUP_INPUT_PO_NUMBER              = PropertiesHelpers.getValue("GROUP_INPUT_PO_NUMBER");
    public static final String GROUP_INVOICE_TOTAL                = PropertiesHelpers.getValue("GROUP_INVOICE_TOTAL");

    public static final String GROUP_SUBMIT_INVOICE_COURSE        = PropertiesHelpers.getValue("GROUP_SUBMIT_INVOICE_COURSE");
    public static final String GROUP_CLICK_INVOICE_JS             = PropertiesHelpers.getValue("GROUP_CLICK_INVOICE_JS");

    public static final String GROUP_BUTTON_NEXT_CONTAINS         = PropertiesHelpers.getValue("GROUP_BUTTON_NEXT_CONTAINS");
    public static final String GROUP_BUTTON_NEXT_TEXT             = PropertiesHelpers.getValue("GROUP_BUTTON_NEXT_TEXT");

    public static final String GROUP_BTN_INVITE_ANOTHER_EMPLOYEE  = PropertiesHelpers.getValue("GROUP_BTN_INVITE_ANOTHER_EMPLOYEE");
    public static final String GROUP_H2_TITLE_INVITE              = PropertiesHelpers.getValue("GROUP_H2_TITLE_INVITE");

    public static final String GROUP_SUBMIT_PAYMENT_DIV           = PropertiesHelpers.getValue("GROUP_SUBMIT_PAYMENT_DIV");
    public static final String GROUP_INVITE_NEW_EMPLOYEE_LINK     = PropertiesHelpers.getValue("GROUP_INVITE_NEW_EMPLOYEE_LINK");

    public static final String GROUP_COURSE_BLOCKS                = PropertiesHelpers.getValue("GROUP_COURSE_BLOCKS");

    // template (use String.format to inject courseName)
    public static final String GROUP_QUANTITY_INPUT_XPATH_TEMPLATE = PropertiesHelpers.getValue("GROUP_QUANTITY_INPUT_XPATH_TEMPLATE");

    public static final String GROUP_CLICK_LOGIN_INPUT            = PropertiesHelpers.getValue("GROUP_CLICK_LOGIN_INPUT");
    public static final String GROUP_PURCHASE_CODES_LINK_2        = PropertiesHelpers.getValue("GROUP_PURCHASE_CODES_LINK_2");
    public static final String GROUP_SELECT_COURSE_INPUT_1        = PropertiesHelpers.getValue("GROUP_SELECT_COURSE_INPUT_1");

    public static final String GROUP_ERROR_INVALID_EMAIL_PASSWORD = PropertiesHelpers.getValue("GROUP_ERROR_INVALID_EMAIL_PASSWORD");
    public static final String GROUP_P_INVOICES                   = PropertiesHelpers.getValue("GROUP_P_INVOICES");
    public static final String GROUP_RESET_CLICK_HERE             = PropertiesHelpers.getValue("GROUP_RESET_CLICK_HERE");
    
    // CorporateDashboardPage Locators
    public static final String GROUP_INVITE_NEW_EMPLOYEE_LINK_2 = PropertiesHelpers.getValue("GROUP_INVITE_NEW_EMPLOYEE_LINK_2");
    public static final String GROUP_EMPLOYEES_LINK              = PropertiesHelpers.getValue("GROUP_EMPLOYEES_LINK");
    public static final String GROUP_EXPORT_BUTTON               = PropertiesHelpers.getValue("GROUP_EXPORT_BUTTON"); 
    
    
    // CorporateResetPasswordPage Locators
    public static final String GROUP_RESET_PASSWORD_TITLE_H2   = PropertiesHelpers.getValue("GROUP_RESET_PASSWORD_TITLE_H2");
    public static final String GROUP_RESET_SUCCESS_MESSAGE     = PropertiesHelpers.getValue("GROUP_RESET_SUCCESS_MESSAGE");
    

    // CorporateInvitePage Locators
    public static final String GROUP_INVITE_NEW_EMPLOYEES_H2          = PropertiesHelpers.getValue("GROUP_INVITE_NEW_EMPLOYEES_H2");
    public static final String GROUP_FIRST_NAME_INPUT                 = PropertiesHelpers.getValue("GROUP_FIRST_NAME_INPUT");
    public static final String GROUP_LAST_NAME_INPUT                  = PropertiesHelpers.getValue("GROUP_LAST_NAME_INPUT");
    public static final String GROUP_EMAIL_ADDRESS_INPUT              = PropertiesHelpers.getValue("GROUP_EMAIL_ADDRESS_INPUT");
    public static final String GROUP_PHONE_NUMBER_INPUT               = PropertiesHelpers.getValue("GROUP_PHONE_NUMBER_INPUT");
    public static final String GROUP_NEXT_BUTTON                      = PropertiesHelpers.getValue("GROUP_NEXT_BUTTON");
    public static final String GROUP_SELECT_COURSES_H3                = PropertiesHelpers.getValue("GROUP_SELECT_COURSES_H3");
    public static final String GROUP_CONFIRMATION_SUBTITLE_DIV        = PropertiesHelpers.getValue("GROUP_CONFIRMATION_SUBTITLE_DIV");
    public static final String GROUP_PAYMENT_DROPDOWN_SPAN            = PropertiesHelpers.getValue("GROUP_PAYMENT_DROPDOWN_SPAN");
    public static final String GROUP_PAYMENT_TYPE_CLASS               = PropertiesHelpers.getValue("GROUP_PAYMENT_TYPE_CLASS");
    public static final String GROUP_GROUP_CODE_DROPDOWN_DIV          = PropertiesHelpers.getValue("GROUP_GROUP_CODE_DROPDOWN_DIV");
    public static final String GROUP_GROUP_CODE_OPTION_2              = PropertiesHelpers.getValue("GROUP_GROUP_CODE_OPTION_2");
    public static final String GROUP_SUBMIT_ASSIGN_COURSE_BUTTON      = PropertiesHelpers.getValue("GROUP_SUBMIT_ASSIGN_COURSE_BUTTON");
    
	
    public static final String GU_CPRCARE_REGISTRATIONPAGE_TITLE = PropertiesHelpers.getValue("GU_CPRCARE_REGISTRATIONPAGE_TITLE");

   	
   	
	   	public static final String CPRCARE_FIRST_NAME = PropertiesHelpers.getValue("CPRCARE_FIRST_NAME");
	   	public static final String CPRCARE_LAST_NAME = PropertiesHelpers.getValue("CPRCARE_LAST_NAME");
	   	public static final String CPRCARE_COMPANY_NAME = PropertiesHelpers.getValue("CPRCARE_COMPANY_NAME");
	   	public static final String CPRCARE_EMAIL_ADDRESS = PropertiesHelpers.getValue("CPRCARE_EMAIL_ADDRESS");
	   	public static final String CPRCARE_PHONE_NUMBER = PropertiesHelpers.getValue("CPRCARE_PHONE_NUMBER");
	   	public static final String CPRCARE_CREATE_PASSWORD = PropertiesHelpers.getValue("CPRCARE_CREATE_PASSWORD");
	   	public static final String CPRCARE_CONFIRM_PASSWORD = PropertiesHelpers.getValue("CPRCARE_CONFIRM_PASSWORD");
	   	public static final String CPRCARE_REGISTER_BUTTON = PropertiesHelpers.getValue("CPRCARE_REGISTER_BUTTON");

	   	public static final String GU_CPRCARE_REGISTER_ERROR_MESSAGE = PropertiesHelpers.getValue("GU_CPRCARE_REGISTER_ERROR_MESSAGE");
	   	public static final String GU_CPRCARE_REGISTER_HERE_VIA_lOGINPAGE = PropertiesHelpers.getValue("GU_CPRCARE_REGISTER_HERE_VIA_lOGINPAGE");
	
	   	public static final String GU_CPRCARE_LOGIN_EMAIL = PropertiesHelpers.getValue("GU_CPRCARE_LOGIN_EMAIL");
	   	public static final String GU_CPRCARE_LOGIN_PASSWORD = PropertiesHelpers.getValue("GU_CPRCARE_LOGIN_PASSWORD");
	   	public static final String GU_CPRCARE_LOGIN_REGISTER_BUTTON = PropertiesHelpers.getValue("GU_CPRCARE_LOGIN_REGISTER_BUTTON");
	
	   	public static final String GU_CPR_LOGIN_INVALID_PASSWORD_MESSAGE = PropertiesHelpers.getValue("GU_CPR_LOGIN_INVALID_PASSWORD_MESSAGE");
	
	   	
	   public static final String CPRCARE_CLICK_HERE_TO_RESET = PropertiesHelpers.getValue("CPRCARE_CLICK_HERE_TO_RESET");
       public static final String CPRCARE_FORGET_PASSWORD_EMAIL = PropertiesHelpers.getValue("CPRCARE_FORGET_PASSWORD_EMAIL");
       public static final String CPRCARE_SEND_INSTRUCTION = PropertiesHelpers.getValue("CPRCARE_SEND_INSTRUCTION");
       public static final String CPRCARE_RESET_PASSWORD_PAGETITLE = PropertiesHelpers.getValue("CPRCARE_RESET_PASSWORD_PAGETITLE"); 	
       public static final String CPRCARE_FORGETPASSWORD_SUCCESS_MESSAGE = PropertiesHelpers.getValue("CPRCARE_FORGETPASSWORD_SUCCESS_MESSAGE");
       public static final String CPRCARE_FORGETPASSWORD_FAILURE_MESSAGE = PropertiesHelpers.getValue("CPRCARE_FORGETPASSWORD_FAILURE_MESSAGE");
       public static final String GU_CPR_COURSETITLE = PropertiesHelpers.getValue("GU_CPR_COURSETITLE");
   	
       public static final String GU_CPRCARE_LOGOUT = PropertiesHelpers.getValue("GU_CPRCARE_LOGOUT");
       public static final String GU_VIEW_INVOICE = PropertiesHelpers.getValue("GU_VIEW_INVOICE");

         
   //GROUPADMIN 
   public static final String GROUP_INPUT_FIRST_NAME       = PropertiesHelpers.getValue("GROUP_INPUT_FIRST_NAME");
   public static final String GROUP_INPUT_LAST_NAME        = PropertiesHelpers.getValue("GROUP_INPUT_LAST_NAME");
   public static final String GROUP_INPUT_COMPANY          = PropertiesHelpers.getValue("GROUP_INPUT_COMPANY");
   public static final String GROUP_INPUT_PHONE            = PropertiesHelpers.getValue("GROUP_INPUT_PHONE");
   public static final String GROUP_INPUT_EMAIL            = PropertiesHelpers.getValue("GROUP_INPUT_EMAIL");
   public static final String GROUP_INPUT_PASSWORD     = PropertiesHelpers.getValue("GROUP_INPUT_PASSWORD");
   public static final String GROUP_INPUT_PASSWORD2   = PropertiesHelpers.getValue("GROUP_INPUT_PASSWORD2");
   public static final String GROUPADMIN_REGISTER_PAGE   = PropertiesHelpers.getValue("GROUPADMIN_REGISTER_PAGE");
   public static final String GROUP_REGISTER_BUTTON   = PropertiesHelpers.getValue("GROUP_REGISTER_BUTTON");
   public static final String GROUP_DASHBOARD_PAGE   = PropertiesHelpers.getValue("GROUP_DASHBOARD_PAGE");
   public static final String GROUP_COUPON_CODE   = PropertiesHelpers.getValue("GROUP_COUPON_CODE");
   public static final String GROUP_SUBMIT_INVOICE_BUTTON   = PropertiesHelpers.getValue("GROUP_SUBMIT_INVOICE_BUTTON");
   public static final String GROUP_FIRST_NAME_ON_CARD   = PropertiesHelpers.getValue("GROUP_FIRST_NAME_ON_CARD");
   public static final String GROUP_LAST_NAME_ON_CARD   = PropertiesHelpers.getValue("GROUP_LAST_NAME_ON_CARD");
   public static final String GROUP_BILLING_ADDRESS   = PropertiesHelpers.getValue("GROUP_BILLING_ADDRESS");
   public static final String GROUP_CARD_EXP_MONTH               = PropertiesHelpers.getValue("GROUP_CARD_EXP_MONTH");
   public static final String GROUP_CARD_EXP_YEAR                = PropertiesHelpers.getValue("GROUP_CARD_EXP_YEAR");
   public static final String GROUP_SAME_AS_BILLING_BUTTON   = PropertiesHelpers.getValue("GROUP_SAME_AS_BILLING_BUTTON");
   public static final String GROUP_SUBMIT_PAYMENT_BUTTON   = PropertiesHelpers.getValue("GROUP_SUBMIT_PAYMENT_BUTTON");
   public static final String GROUP_ORDER_CONFIRMATION_MSG   = PropertiesHelpers.getValue("GROUP_ORDER_CONFIRMATION_MSG");
   public static final String GROUP_CODES_REPORT_TAB   = PropertiesHelpers.getValue("GROUP_CODES_REPORT_TAB");
   public static final String GROUP_DISCOUNT_CODES_TITLE   = PropertiesHelpers.getValue("GROUP_DISCOUNT_CODES_TITLE");
   public static final String GROUP_SAVE_CHANGES_BUTTON   = PropertiesHelpers.getValue("GROUP_SAVE_CHANGES_BUTTON");
   public static final String GROUP_PROFILE_TAB   = PropertiesHelpers.getValue("GROUP_PROFILE_TAB");
   public static final String GROUP_PROFILE_MOBILE_NUMBER   = PropertiesHelpers.getValue("GROUP_PROFILE_MOBILE_NUMBER");
   public static final String GROUP_PROFILE_NAME   = PropertiesHelpers.getValue("GROUP_PROFILE_NAME");
   public static final String GROUP_DISCOUNT_CODES   = PropertiesHelpers.getValue("GROUP_DISCOUNT_CODES");
   public static final String GROUP_CHECKBOX   = PropertiesHelpers.getValue("GROUP_CHECKBOX");
   public static final String GROUP_TOTAL_INVOICE   = PropertiesHelpers.getValue("GROUP_TOTAL_INVOICE");
   public static final String GROUP_VIEWCODE_CUSTOMER_INFO_PHONENUMBER   = PropertiesHelpers.getValue("GROUP_VIEWCODE_CUSTOMER_INFO_PHONENUMBER");
   public static final String GROUP_VIEWCODE_CUSTOMER_INFO_NAME   = PropertiesHelpers.getValue("GROUP_VIEWCODE_CUSTOMER_INFO_NAME");
   public static final String GROUP_ERROR_MESSAGE   = PropertiesHelpers.getValue("GROUP_ERROR_MESSAGE");
   public static final String GROUP_SHIPPING_FIRSTNAME   = PropertiesHelpers.getValue("GROUP_SHIPPING_FIRSTNAME");
   public static final String GROUP_SHIPPING_LASTNAME   = PropertiesHelpers.getValue("GROUP_SHIPPING_LASTNAME");
   public static final String GROUP_SHIPPING_ADDRESS   = PropertiesHelpers.getValue("GROUP_SHIPPING_ADDRESS");
   public static final String GROUP_SHIPPING_CITY   = PropertiesHelpers.getValue("GROUP_SHIPPING_CITY");
   public static final String GROUP_SHIPPING_STATE_SELECT   = PropertiesHelpers.getValue("GROUP_SHIPPING_STATE_SELECT");
   public static final String GROUP_SHIPPING_ZIP   = PropertiesHelpers.getValue("GROUP_SHIPPING_ZIP");
   
   

    
    public static String getExtentReportFilePath() {
//        if (EXTENT_REPORT_FILE_PATH.isEmpty()) {
            EXTENT_REPORT_FILE_PATH = ReportUtils.createExtentReportPath();
//        }
        return EXTENT_REPORT_FILE_PATH;
    }

}
