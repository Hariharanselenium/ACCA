@SingleUser @fulltest 
 
Feature: SU_TC27_Attend_Quiz_of_the_Enrolled_Course

@SU_TC_27_Attend_Quiz_of_the_Enrolled_Course 
Scenario: SU_TC27_Attend_Quiz_of_the_Enrolled_Course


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
  And GroupUser enter quantity as 6 for "Combo: CPR/AED & First Aid & Bloodborne HealthCare Provider" course
  And GroupUser enter "Rohan" in Purchase Order 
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
  When The GroupUser clicks the Logout
	Then The GroupUser should be redirected to the login page





 Given User navigate to "https://staging-cprcare.gitview.net/register" for SingleUser registration 
 When User enters the following valid registration details:
    | Field         | Value                |
    | First Name    | John1                |
    | Last Name     | Doe1                 |
    | Phone Number  | 98765432109          |
    | Email Address | john.doe@gmail.com   |
    | Username      | johndoe              |
    | Password      | Secure@123           |
    | Confirm Password | Secure@123        |
  And User agrees to the Terms and Privacy Policy
  And User clicks on the Register Now button
  Then User should redirected to the dashboard Page

  When User clicks on the Student Profile from the main menu  
  And User enters new group code
  And User clicks on the Save Changes button in the group code section
  Then User clicks on the OK button for code alert 
  
  When User clicks on the dashboard from the main menu
  And User clicks the Take Quiz button in the dashboard
  Then User lands on the "All Course Combo" Quiz Page

  When User attends all the 30 questions for All Course Combo
  And User taps on the Submit Quiz button
  Then User lands on the Quiz Success Page
  
  