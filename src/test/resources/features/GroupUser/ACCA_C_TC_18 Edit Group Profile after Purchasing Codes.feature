@GroupUser @fulltest
Feature: C_TC_18 Edit Group Profile after Purchasing Codes

  @C_TC_18_Edit_Group_Profile_after_Purchasing_Codes
  Scenario: C_TC_18 Edit Group Profile after Purchasing Codes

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
  And GroupUser clicks on Same as billing button
  And GroupUser clicks on Submit Payment button
  Then GroupUser should be navigated to the Order Confirmation page

  When GroupUser tap on GroupCodes Report tab
  Then User should land on GroupCodes Report page

  When GroupUser fetch all the Codes generated 
  And GroupUser tap on Group Profile tab
  And GroupUser edit the contact details
  And GroupUser tap on Save Changes button
  Then GroupUser should be able to see the Success msg Your contact information has been successfully saved. 
 
  When GroupUser tap on GroupCodes Report tab
  Then GroupUser should be able to see the changes made in Group Profile


    
    
    

