@SingleUser @fulltest
Feature: SU_TC_15 Quiz Pass Scenario

  @SU_TC_15_Quiz_Pass_Scenario
  Scenario: TC_15 Quiz Pass Scenario
  Given User navigate to "https://staging-cprcare.gitview.net/register" for SingleUser registration 
  When User enters the following valid registration details:
    | Field         | Value                |
    | First Name    | John1                |
    | Last Name     | Doe1                 |
    | Phone Number  | 98765432109          |
    | Email Address | john.doe@example.com |
    | Username      | johndoe              |
    | Password      | Secure@123           |
    | Confirm Password | Secure@123        |
  And User agrees to the Terms and Privacy Policy
  And User clicks on the Register Now button
  Then User is on the Are you a Healthcare Provider? page

  When User selects "Yes - I am a Healthcare Professional"
  Then User should be navigated to the Please choose your profession page

  When User selects the Course Combo as "All Course Combo"
  Then User should be navigated to the Course Selection page

  When User taps on the Take Quiz button
  Then User lands on the "All Course Combo" Quiz Page

   When User attends all the 30 questions for All Course Combo
  And User taps on the Submit Quiz button
  Then User lands on the Quiz Success Page

    

    