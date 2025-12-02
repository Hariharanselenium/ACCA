 @SingleUser @fulltest
Feature: SU_TC06_login_valid_credentials  

@SU_TC06_login_valid_credentials  
Scenario: TC_06 Login with Valid Credentials
  Given User navigates to the login page "https://staging-cprcare.gitview.net/user/login"
  When User enters valid login credentials:
    | Field    | Value              |
    | Username | johndoeshankar     |
    | Password | 123456             |
  And User clicks on the Login button
 Then User should redirected to the dashboard Page

