@GroupUser @fulltest 
Feature: C_TC_02_Registration_with_leaving_one_mandatory_field_blank
 
  @C_TC_02_Registration_with_leaving_one_mandatory_field_blank 
  Scenario: C_TC_02 Registration with leaving one mandatory field blank 
  Given The GroupUser navigate to "https://staging-cprcare.gitview.net/groupdiscount" for Group registration 
  When The User enters the groupadmin registration details with leaving one mandatory field blank:
    | Field        	    | Value               |
    | First Name    	  | John                |
    | Last Name      	  | Doe                 |
    | Company Name 	    | Thinktime           |
    | Phone Number 	    | 09876541239         |
    | Email Address 	  | john.doe@gmail.com  |
    | Create Password   | Secure@123          |
    | Confirm Password  | Secure@123          |
   And The GroupUser clicks on the Register button
   Then The GroupUser should see the missing field error message


