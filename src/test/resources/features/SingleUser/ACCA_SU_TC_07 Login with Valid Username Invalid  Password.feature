 @SingleUser @fulltest
Feature: SU_TC07_Login_with_Valid_Username_Invalid_Password 

@SU_TC07_Login_with_Valid_Username_Invalid_Password 
Scenario: TC_07 Login with Valid Username Invalid  Password
  Given User navigates to the login page "https://staging-cprcare.gitview.net/user/login"
  When User enters invalid login credentials:
    | Field    | Value              |
    | Username | JohnDoeShankar     |
    | Password | 12345678           |
  And User clicks on the Login button
  Then User should see an error message "Invalid username/password!"
  

