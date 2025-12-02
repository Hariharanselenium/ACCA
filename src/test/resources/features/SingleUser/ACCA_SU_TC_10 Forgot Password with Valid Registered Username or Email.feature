 @SingleUser @fulltest
Feature:SU_TC10_Forgot_Password_with_Valid_Registered_Username_or_Email

@SU_TC10_Forgot_Password_with_Valid_Registered_Username_or_Email
Scenario: TC_10 Forgot Password with Valid Registered Username or Email 
  Given User navigates to the login page "https://staging-cprcare.gitview.net/user/login"
  When User clicks on Click Here to Reset
  Then User should redirected to the Reset Password page 
  When User enter the Username/Email as "johndoe"
  And User hit the Send Instructions
  Then User should see the message "Instructions have been emailed on how to reset your password."
