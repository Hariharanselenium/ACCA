@GroupUser @fulltest
Feature: C_TC_06_Login_With_Valid_Username_And_Invalid_Password
 
  @C_TC_06_Login_With_Valid_Username_And_Invalid_Password
  Scenario: C_TC_06_Login_With_Valid_Username_And_Invalid_Password
    Given The GroupUser navigates to the login page "https://staging-cprcare.gitview.net/groupadmin/login"
    When The GroupUser enters the following login credentials:
      | Field    | Value                      |
      | Email    | john.doe@example.com		    |
      | Password | 12345678                   |
    And The GroupUser clicks the Login button
    Then The GroupUser should see an error message "Your email / password combination is invalid." on the login page
