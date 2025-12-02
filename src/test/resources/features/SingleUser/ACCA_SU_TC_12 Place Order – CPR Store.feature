 @SingleUser @fulltest
Feature: SU_TC12_Place_Order_CPR_Store 

@SU_TC12_Place_Order_CPR_Store  

Scenario: SU_TC12_Place Order - CPR Store
  Given User navigate to "https://staging-cprcare.gitview.net/register" for SingleUser registration 
  When User enters the following valid registration details:
    | Field         | Value                |
    | First Name    | John1                |
    | Last Name     | Doe1John1            |
    | Phone Number  | 98765432109          |
    | Email Address | john.doe@gmail.com   |
    | Username      | johndoe              |
    | Password      | Secure@123           |
    | Confirm Password | Secure@123        |
  And User agrees to the Terms and Privacy Policy
  And User clicks on the Register Now button
  Then User should redirected to the dashboard Page

  When User clicks on the Store button
  Then User should redirected to the Store Page

  When User adds the "ACCA CPR and First Aid Combo Student Manual" to the cart
  And User taps on Proceed to Checkout button 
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
