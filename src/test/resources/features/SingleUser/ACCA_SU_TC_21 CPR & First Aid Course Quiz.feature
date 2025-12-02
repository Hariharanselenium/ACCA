 @SingleUser @fulltest
Feature: SU_TC_21_CPR&First_Aid_Course_Quiz

@SU_TC_21_CPR_First_Aid_Course_Quiz
Scenario: SU_TC_21 CPR & First Aid Course Quiz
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
  And User selects the Course Combo as "Both - CPR & First Aid Course"
  Then User should be navigated to the Single Course page
   
  When User tab on the No - I don’t need this course
  Then User should be navigated to the CPR & First Aid Course Selection page

  When User taps on the Take Quiz button
  Then User lands on the "Both - CPR & First Aid Course" Quiz Page

  When User attends all the 20 questions for "Both - CPR & First Aid Course"
  And User taps on the Submit Quiz button
  Then User lands on the Quiz Success Page
  
  
  


  


