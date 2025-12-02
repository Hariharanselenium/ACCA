   @SingleUser @fulltest
Feature: SU_TC09_Login_with_InValid_Username_valid_Password

 @SU_TC09_Login_with_InValid_Username_valid_Password
Scenario: TC_09 Login with Invalid Username valid  Password
  Given User navigates to the login page "https://staging-cprcare.gitview.net/user/login"
  When User enters invalid login credentials:
    | Field    | Value              |
    | Username | JohnDoeShank       |
    | Password | 123456             |
  And User clicks on the Login button
  Then User should see an error message "Invalid username/password!"
  

