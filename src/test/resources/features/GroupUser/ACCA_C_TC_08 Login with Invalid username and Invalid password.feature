@GroupUser @fulltest
Feature: C_TC_08_Login_With_invalid_Username_And_invalid_Password

  @C_TC_08_Login_With_Invalid_Username_And_Invalid_Password
  Scenario: C_TC_08_Login_With_invalid_Username_And_invalid_Password
    Given The GroupUser navigates to the login page "https://staging-cprcare.gitview.net/groupadmin/login"
    When The GroupUser enters the following login credentials:
      | Field    | Value                    |
      | Email    |jdhfdofd@gmail.com	  	  |
      | Password | 00000                    |
    And The GroupUser clicks the Login button
    Then The GroupUser should see an error message "Your email / password combination is invalid." on the login page
