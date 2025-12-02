@GroupUser @fulltest
Feature: C_TC_19 Download and check the invoice copy

  @C_TC_19_Download_and_check_the_invoice_copy
  Scenario: C_TC_19 Download and check the invoice copy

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
   
  When GroupUser enter quantity as 8 for "Combo: CPR/AED & First Aid & Bloodborne HealthCare Provider" course
  And GroupUser enter "Rohan" in Purchase Order
  #And GroupUser applies a coupon code "AUTO123"
  #Then Group user should be able to see that the coupon has been applied successfully.
  
  And GroupUser tap the Pay Invoice button
  Then GroupUser should be navigated to the Invoice Payment page
  Then GroupUser able to view the invoice
 

    
    
    

