@GroupUser @fulltest 
Feature: C_TC_04_Registration_as_new_user_from_login_page

  @C_TC_04_Registration_as_new_user_from_login_page 
  Scenario: C_TC_04 Registration as new user from login page
  Given The GroupUser navigates to the login page "https://staging-cprcare.gitview.net/groupadmin/login"
  When The User clicks on Register Here
  Then The User should redirected to the group registration page
  When The User enters the groupadmin registration details:
    | Field        	    | Value               |
    | First Name    	  | John                |
    | Last Name      	  | Doe                 |
    | Company Name 	    | Thinktime           |
    | Phone Number 	    | 09876541239         |
    | Email Address 	  | john.doe@gmail.com  |
    | Create Password   | Secure@123          |
    | Confirm Password  | Secure@123          |
  And The GroupUser clicks on the Register button
  Then The GroupUser should redirected to the groupadmin dashboard page 

