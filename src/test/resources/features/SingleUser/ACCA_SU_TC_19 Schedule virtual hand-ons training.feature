@SingleUser @fulltest
Feature: SU_TC_19_Schedule_Virtual_HandsOn_Training

  @SU_TC_19_Schedule_Virtual_HandsOn_Training
  Scenario: TC_19_Schedule_Virtual_HandsOn_Training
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

  When User Tap on Hands-on kit
  Then User lands on Hands-on Kit Page
  
  When User available selects the date 
  And User taps on Purchase Hands-on Training
  Then User lands on the Cart Page
    
  When User taps on Proceed to Checkout button in card page 
  Then User lands on the Checkout Page
 
  When User enters the payment details:
    |Field                 | Value                       |
    |Card Number           | 4242424242424242            |
    |ExpirationMonth       | 12                          |
    |ExpirationYear        | 27                          |
    |CVV Code              | 123                         |
    |Full Name on Card     | johndoe                     |
    |Billing Address       | 20, East Street Hanover, MA, USA      |
    |Billing City          | London                      |
    |Billing State         | Texas                       |
    |Billing Zip           | 11233                       |
    
  And User clicks on Save button
  And User enters shipping address details:
      | Field       | Value               |
      | First Name  | John                |
      | Last Name   | Doe                 |
      | Company     | ABC Corporation     |
      | Address     | 123 Main Street     |
      | City        | New York            |
      | State       | New York            |
      | Zip         | 10001               |  
  And User clicks on the Save button
  And User tap on Submit Order button
  Then User lands on the ThankYou Page
    
    
    
    
      
 
    
