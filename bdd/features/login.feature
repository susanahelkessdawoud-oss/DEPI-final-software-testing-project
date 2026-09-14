Feature: Login
  As a registered customer of the LambdaTest E-Commerce Playground
  I want to log in to my account
  So that I can access my orders, wishlist, and account details

  # Scenarios below are derived from Manual_Test_Cases.xlsx > "login" sheet (Sign in TC_01 - TC_09)

  Background:
    Given the user is on the login page

  Scenario: Successful login with valid credentials
    # Source: Sign in TC_01
    Given the user has a registered account with a valid email and password
    When the user enters a valid email and a valid password
    And the user clicks the "Login" button
    Then the user should be redirected to their account page

  Scenario: Login fails with an invalid password
    # Source: Sign in TC_02
    Given the user has a registered account
    When the user enters a valid email and an invalid password
    And the user clicks the "Login" button
    Then an "invalid password" error message should be displayed

  Scenario: Login fails with an invalid email
    # Source: Sign in TC_03
    When the user enters an invalid email and a valid password
    And the user clicks the "Login" button
    Then an "invalid email" error message should be displayed

  Scenario: Login fails with empty email and password
    # Source: Sign in TC_04
    When the user leaves the email and password fields empty
    And the user clicks the "Login" button
    Then an "Email & Password are required" error message should be displayed

  Scenario: Login fails with an empty email field
    # Source: Sign in TC_05
    When the user leaves the email field empty and enters a valid password
    And the user clicks the "Login" button
    Then an "Email is required" error message should be displayed

  Scenario: Login fails with an empty password field
    # Source: Sign in TC_06
    When the user enters a valid email and leaves the password field empty
    And the user clicks the "Login" button
    Then a "Password is required" error message should be displayed

  Scenario: Login fails with an unregistered email
    # Source: Sign in TC_07
    When the user enters an unregistered email and a valid password
    And the user clicks the "Login" button
    Then an error message indicating the email was not found should be displayed

  Scenario: Login fails with spaces-only password
    # Source: Sign in TC_09
    When the user enters a valid email and a password containing only spaces
    And the user clicks the "Login" button
    Then an "invalid password" error message should be displayed
