@GroupUser @fulltest
Feature: C_TC_13_Purchase_0_course

  @C_TC_13_Purchase_0_course
  Scenario: C_TC_13 Purchase 0 course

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
  Then GroupUser should redirected to the Groupadmin dashboard page 
   
  When GroupUser enter "Rohan" in Purchase Order
  And GroupUser tap the Pay Invoice button

  Then Group user should be able to see that alert Cannot submit blank invoices!
  

  




    
    
    

