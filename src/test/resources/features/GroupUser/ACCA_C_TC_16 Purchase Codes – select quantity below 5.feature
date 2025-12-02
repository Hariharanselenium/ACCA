@GroupUser @fulltest
Feature: C_TC_16 Purchase Codes – select quantity below 5

  @C_TC_16_Purchase_Codes_select_quantity_below_5
  Scenario: C_TC_16 Purchase Codes – select quantity below 5

  Given The GroupUser navigate to "https://staging-cprcare.gitview.net/groupdiscount" for Group registration 
  When The User enters the groupadmin registration details:
    | Field             | Value               |
    | First Name        | John                |
    | Last Name         | Doe                 |
    | Company Name      | Thinktime           |
    | Phone Number      | 09876541239         |
    | Email Address     | john.doe@gmail.com  |
    | Create Password   | Secure@123          |
    | Confirm Password  | Secure@123          |
  And The GroupUser clicks on the Register button
  Then GroupUser should redirected to the Groupadmin dashboard page 
   
  When GroupUser enter quantity as 1 for "Combo: CPR/AED & First Aid & Bloodborne HealthCare Provider" course
  And GroupUser enter quantity as 1 for "HIPAA Course" course
  And GroupUser enter quantity as 1 for "PALS Course" course
  And GroupUser enter quantity as 1 for "ACLS Course" course
  And GroupUser enter "Rohan" in Purchase Order
  And GroupUser tap the Pay Invoice button

  Then Group user should be able to see that alert The total number of courses per invoice must be at least 5!
  

  




    
    
    

