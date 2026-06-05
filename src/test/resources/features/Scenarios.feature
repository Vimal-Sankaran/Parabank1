Feature: ParaBank Customer Registration

  Scenario: Register a new customer in ParaBank

    Given I enter first name "John" in registration page
    And I enter last name "Smith" in registration page
    And I enter address "12 Anna Street" in registration page
    And I enter city "Chennai" in registration page
    And I enter state "TN" in registration page
    And I enter zip code "600001" in registration page
    And I enter phone number "9876543210" in registration page
    And I enter SSN "123456789" in registration page
    And I enter username "Sana134" in registration page
    And I enter password "demo123" in registration page
    And I enter confirm password "demo123" in registration page
    When I click register button in registration page
    And I make bill payment"1000.00" from savings account0 to Payee "TC02" using json file"TC01"
  Scenario: Make Bill Payment Using Payee Data from JSON
      Given I register customer with json "TC03"
      And I make bill payment"1000.00" from savings account0 to Payee "TC03" using json file"TC01"
Scenario: Update the contact details
  Given I register customer with json "TC02"
  And I update customer info in Json"TC03"
