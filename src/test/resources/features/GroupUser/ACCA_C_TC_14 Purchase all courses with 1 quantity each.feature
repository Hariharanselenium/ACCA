@GroupUser @fulltest
Feature: C_TC_14 Purchase all courses with 1 quantity each

  @C_TC_14_Purchase_all_courses_with_1_quantity_each
  Scenario: C_TC_14 Purchase all courses with 1 quantity each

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
   
  When GroupUser enter quantity as 1 for "Combo: CPR/AED & First Aid & Bloodborne" course
  And GroupUser enter quantity as 1 for "Combo: CPR/AED & First Aid & Bloodborne HealthCare Provider" course
  And GroupUser enter quantity as 1 for "Combo: CPR/AED & First Aid" course
  And GroupUser enter quantity as 1 for "Combo: CPR/AED & First Aid HealthCare Provider" course
  And GroupUser enter quantity as 1 for "Single: CPR/AED Course" course
  And GroupUser enter quantity as 1 for "Single: CPR/AED Course Health Care Provider" course
  And GroupUser enter quantity as 1 for "Single: FirstAid Course" course
  And GroupUser enter quantity as 1 for "Single: Bloodborne Pathogens" course
  And GroupUser enter quantity as 1 for "HIPAA Course" course
  And GroupUser enter quantity as 1 for "PALS Course" course
  And GroupUser enter quantity as 1 for "ACLS Course" course
  And GroupUser enter "Rohan" in Purchase Order
  #And GroupUser applies a coupon code "AUTO123"
  #Then Group user should be able to see that the coupon has been applied successfully.
  
  And GroupUser tap the Pay Invoice button
  Then GroupUser should be navigated to the Invoice Payment page
    
  When GroupUser enters the payment details:
    | Field                | Value                |
    | First Name on Card   | john                 |
    | Last Name on Card    | doe                  |
    | Card Number          | 4242424242424242     |
    | Expiration Month     | 12                   |
    | Expiration Year      | 2027                 |
    | CVV Code             | 123                  |
    | Address              | 123 Main Street      |
    | City                 | New York             |
    | State                | CA - California      |
    | Zip                  | 10001                | 
  And GroupUser clicks on Same as billing button
  And GroupUser clicks on Submit Payment button
  Then GroupUser should be navigated to the Order Confirmation page

  When GroupUser tap on GroupCodes Report tab
  Then User should land on GroupCodes Report page

  When GroupUser fetch all the Codes generated 
  




    
    
    

