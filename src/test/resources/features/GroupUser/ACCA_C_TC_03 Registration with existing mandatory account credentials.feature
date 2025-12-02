@GroupUser @fulltest 
Feature: C_TC_03_Registration_with_existing_mandatory_account_credentials
 
  @C_TC_03_Registration_with_existing_mandatory_account_credentials 
  Scenario: C_TC_03 Registration with existing mandatory account credentials 
  Given The GroupUser navigate to "https://staging-cprcare.gitview.net/groupdiscount" for Group registration 
  When The User enters the groupadmin registration details with existing mandatory account credentials:
    | Field        	    | Value               |
    | First Name    	  | John                |
    | Last Name      	  | Doe                 |
    | Company Name 	    | Thinktime           |
    | Phone Number 	    | 09876541239         |
    | Email Address 	  | john.doe@gmail.com  |
    | Create Password   | Secure@123          |
    | Confirm Password  | Secure@123          |
   And The GroupUser clicks on the Register button
   Then The GroupUser should see the existing account error message


