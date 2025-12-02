@GroupUser @fulltest
Feature: C_TC_22 Different Payment and Shipping Address

  @C_TC_22_Different_Payment_and_Shipping_Address
  Scenario: C_TC_22 Different Payment and Shipping Address
  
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
    
  When GroupUser enters the shipping details:
    | Field                | Value                |
    | First Name           | john                 |
    | Last Name            | doe                  |
    | Address              | 143 Main Street      |
    | City                 | New York             |
    | State                | MS - Mississippi     |
    | Zip                  | 39759                | 
  #And GroupUser clicks on Same as billing button
  And GroupUser clicks on Submit Payment button
  Then GroupUser should be navigated to the Order Confirmation page

  When GroupUser tap on GroupCodes Report tab
  Then User should land on GroupCodes Report page

  When GroupUser fetch all the Codes generated 
  




    
    
    

