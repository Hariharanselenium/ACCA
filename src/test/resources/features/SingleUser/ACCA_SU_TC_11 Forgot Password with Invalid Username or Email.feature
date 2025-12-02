 @SingleUser @fulltest
Feature:SU_TC11_Forgot_Password_with_Invalid_Username_or_Email

@SU_TC11_Forgot_Password_with_Invalid_Username_or_Email
Scenario: TC_11 Forgot Password with Invalid Username or Email 

  Given User navigates to the login page "https://staging-cprcare.gitview.net/user/login"
  When User clicks on Click Here to Reset
  Then User should redirected to the Reset Password page 
  When User enter the Invalid Username/Email as "Mythili100"
  And User hit the Send Instructions
  Then User should see the failure message "We do not have that username or email address in our records."