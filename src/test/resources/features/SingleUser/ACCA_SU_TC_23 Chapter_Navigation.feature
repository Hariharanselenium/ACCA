@SingleUser @fulltest
Feature: SU_TC23_Chapter_Navigation

  @SU_TC23_Chapter_Navigation
  Scenario: SU_TC23_Chapter_Navigation
    Given User navigate to "https://staging-cprcare.gitview.net/register" for SingleUser registration 
    When User enters the following valid registration details:
      | Field            | Value                |
      | First Name       | John1                |
      | Last Name        | Doe1                 |
      | Phone Number     | 98765432109          |
      | Email Address    | john.doe@example.com |
      | Username         | johndoe              |
      | Password         | Secure@123           |
      | Confirm Password | Secure@123           |
    And User agrees to the Terms and Privacy Policy
    And User clicks on the Register Now button
    Then User is on the Are you a Healthcare Provider? page

    When User selects "Yes - I am a Healthcare Professional"
    Then User should be navigated to the Please choose your profession page

    When User selects the Course Combo as "All Course Combo"
    Then User should be navigated to the Course Selection page 

    When User navigates through all courses and validates each chapter title:
      | CourseName              |
      | Healthcare Provider CPR |
      | First Aid Course        |
      | Bloodborne Course       |