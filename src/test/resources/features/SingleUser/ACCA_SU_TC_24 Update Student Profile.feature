@SingleUser @fulltest 
   Feature: SU_TC24_Update_Student_Profile  
  @SU_TC24_Update_Student_Profile 
  
  Scenario: TC_24 Update Student Profile  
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
  And User updates the following mailing information:
    | Email Address    | abcde@gmail.com    |
    | Phone Number     | (987) 654-3211     |
    | Mailing Address  | abc@gmail.com      |
    | City             | Adak               |
    | State            | Alaska             |
    | Zip Code         | 99546              |
  And User clicks on the Save Changes button
  And User clicks on the OK button in the confirmation dialog
  And User updates the password details:
    | Field               | Value        |
    | Current Password    | Secure@123   |
    | New Password        | Secure@456   |
    | Confirm Password    | Secure@456   |
  And User clicks on the Save Changes button in the password section
  Then User should see the message Your password has been successfully updated
  
  