@GroupUser @fulltest
Feature: C_TC_07_Login_With_Valid_Username_And_Invalid_Password

  @C_TC_07_Login_With_Invalid_Username_And_Valid_Password
  Scenario: C_TC_07_Login_With_Valid_Username_And_Invalid_Password
    Given The GroupUser navigates to the login page "https://staging-cprcare.gitview.net/groupadmin/login"
    When The GroupUser enters the following login credentials:
      | Field    | Value                      |
      | Email    | acbzyx@gmail.com			      |
      | Password | 654321                     |
    And The GroupUser clicks the Login button
    Then The GroupUser should see an error message "Your email / password combination is invalid." on the login page
