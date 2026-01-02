Feature: User Registration

  Scenario: Register a new user and delete the account successfully
    Given the user launches the browser
    And the user navigates to the Automation Exercise home page
    Then the home page should be visible successfully

    When the user clicks on the "Signup / Login" button
    Then the "New User Signup!" section should be visible

    When the user enters name and email address
    And the user clicks on the "Signup" button
    Then the "ENTER ACCOUNT INFORMATION" section should be visible

    When the user fills account information with title, name, email, password, and date of birth
    And the user selects the "Sign up for our newsletter!" checkbox
    And the user selects the "Receive special offers from our partners!" checkbox

    And the user fills address details including first name, last name, company, address, address2, country, state, city, zipcode, and mobile number
    And the user clicks on the "Create Account" button

    Then the "ACCOUNT CREATED!" message should be visible
    When the user clicks on the "Continue" button
    Then the "Logged in as username" label should be visible

    When the user clicks on the "Delete Account" button
    Then the "ACCOUNT DELETED!" message should be visible
    And the user clicks on the "Continue" button

