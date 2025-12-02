@GroupUser @fulltest
Feature: C_TC_01_Groupadmin_Registration_with_Valid_Details

  @C_TC_01_Groupadmin_Registration_with_Valid_Details 
  Scenario: C_TC_01 Groupadmin Registration with Valid Details
  Given The GroupUser navigate to "https://staging-cprcare.gitview.net/groupdiscount" for Group registration 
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