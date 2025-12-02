@GroupUser @fulltest
Feature: C_TC_05_Login_With_Valid_Credentials

  @C_TC_05_Login_With_Valid_Credentials
  Scenario:  C_TC_05_Login_With_Valid_Credentials
    Given The GroupUser navigates to the login page "https://staging-cprcare.gitview.net/groupadmin/login"
    When The GroupUser enters the following login credentials:
      | Field    | Value                      	  |
      | Email    | john.doe@example.com			      |
      | Password | Secure@123                     |
    And The GroupUser clicks the Login button
    Then The GroupUser should be redirected to the dashboard page


