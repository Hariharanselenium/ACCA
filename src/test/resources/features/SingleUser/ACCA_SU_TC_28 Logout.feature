 @SingleUser @fulltest
Feature: SU_TC28_logout 

@SU_TC28_logout 
Scenario: TC_28 Logout   
  Given User navigates to the login page "https://staging-cprcare.gitview.net/user/login?version=v2"
  When User enters valid login credentials:
    | Field    | Value              |
    | Username | johndoeshankar     |
    | Password | 123456             |
  And User clicks on the Login button
  Then User should redirected to the dashboard Page
  When User clicks on the Logout button from the main menu
  Then User should be logged out and redirected to the Home page