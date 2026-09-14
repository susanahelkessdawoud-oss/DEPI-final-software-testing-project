Feature: Registration
  As a new visitor to the LambdaTest E-Commerce Playground
  I want to create an account
  So that I can place orders and track my order history

  # Scenarios below are derived from Manual_Test_Cases.xlsx > "Register" sheet

  Background:
    Given the user is on the account registration page

  Scenario: Successful registration with valid details
    When the user fills in the registration form with valid first name, last name, email, and password
    And the user submits the registration form
    Then the account should be created successfully
    And the user should see an account confirmation message

  Scenario: Registration fails with a required field left empty
    When the user leaves a required field empty on the registration form
    And the user submits the registration form
    Then a validation error should be displayed for the missing field
    And the account should not be created

  Scenario: Registration fails with an already-registered email
    Given an account already exists with a given email
    When the user tries to register again using the same email
    And the user submits the registration form
    Then a "warning: an account already exists" error message should be displayed

  Scenario: Registration fails with an invalid email format
    When the user enters an invalid email format in the registration form
    And the user submits the registration form
    Then an "E-Mail Address does not appear to be valid" error message should be displayed

  Scenario: Registration fails when password confirmation does not match
    When the user enters a password and a different value in the confirm-password field
    And the user submits the registration form
    Then a "password confirmation does not match" error message should be displayed

  Scenario: Registration form enforces minimum password length
    When the user enters a password shorter than the minimum required length
    And the user submits the registration form
    Then a validation error should be displayed indicating the minimum password length
