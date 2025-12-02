@GroupUser @fulltest
Feature: C_TC_23_Logout

@C_TC_23_Logout 

Scenario: C_TC_23 Logout
	Given The GroupUser navigates to the login page "https://staging-cprcare.gitview.net/groupadmin/login"
	When The GroupUser enters the following login credentials:
	      | Field    | Value                      |
	      | Email    | abc3@gmail.com			        |
	      | Password | 654321                     |
	And The GroupUser clicks the Login button
	Then The GroupUser should be redirected to the dashboard page
	When The GroupUser clicks the Logout
	Then The GroupUser should be redirected to the login page

