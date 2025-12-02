@SingleUser @fulltest
Feature: SU_TC18_Certificate_download

  @SU_TC18_Certificate_download
  Scenario: SU_TC18_Certificate_download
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

  When User taps on Next button on the page
  Then User lands on the Payment Page

  When User enters the following payment card details:
      | Field           | Value            |
      | Card Number     | 4242424242424242 |
      | Expiration Month| 12               |
      | Expiration Year | 2027             |
      | CVV             | 123              |
      | CardName        | John             |
  And User taps on continue button
  Then User lands on the Billing and Shipping Address Page

  When User enters the following shipping and billing details:
      | Field          | Value              |
      | First Name     | John               |
      | Last Name      | Doe                |
      | Address Line 1 | 123 Main Street    |
      | City           | New York           |
      | State          | NY                 |
      | Zip Code       | 10001              |
      | Country        | USA                |
  And User taps on the Same as Billing Address radio button
  #And User enters the Coupon Code "AUTO10"
  And User taps on the Submit Payment button
  Then User lands on the Continuous Education Credits and Course Renewal Page

  When User taps on I Accept
  Then User lands on the Congratulations Page
  
  When User taps on the Continue button
  Then User lands on American Healthcare Academy Reviews window
  And User lands on the Learntastic Page
  
  #When User select the category in the popup
  #And Click on Save button
  
  When User clicks on the more options
  And User clicks on the download CE certificate
  And User fill Evaluation form to download the certificate
  Then User able to see the downloaded certificate 
    