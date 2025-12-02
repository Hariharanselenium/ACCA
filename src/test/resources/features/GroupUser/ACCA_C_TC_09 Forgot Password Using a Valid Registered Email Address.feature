@GroupUser @fulltest
Feature: C_TC_09_Forgot_Password_With_Valid_Registered_Email

@C_TC_09_Forgot_Password_With_Valid_Registered_Email
Scenario: TC_09 Verify Forgot Password functionality using a valid registered email address
  Given The GroupUser navigates to the login page "https://staging-cprcare.gitview.net/groupadmin/login"
 # When The GroupUser enters valid registered email as "abc3@gmail.com"
  When The GroupUser clicks on Click Here to Reset
  Then The GroupUser should be redirected to the Group Reset Password page
  When The GroupUser enters the Email as "abc3@gmail.com"
  And The GroupUser clicks the Send Instructions button
  Then A confirmation message should be displayed as "Instructions have been emailed on how to reset your password."
