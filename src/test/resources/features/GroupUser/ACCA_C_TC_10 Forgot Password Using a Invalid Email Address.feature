@GroupUser @fulltest
Feature: C_TC_10_Forgot_Password_With_Invalid_Email

@C_TC_10_Forgot_Password_With_Invalid_Email
Scenario: C_TC_10 Verify Forgot Password functionality using a invalid email address
  Given The GroupUser navigates to the login page "https://staging-cprcare.gitview.net/groupadmin/login"
 # When The GroupUser enters valid registered email as "abc3@gmail.com"
  When The GroupUser clicks on Click Here to Reset
  Then The GroupUser should be redirected to the Group Reset Password page
  When The GroupUser enters the invalid email as "a0b0c@gmail.com"
  And The GroupUser clicks the Send Instructions button
  Then A Confirmation text message should be displayed as "User not found."
