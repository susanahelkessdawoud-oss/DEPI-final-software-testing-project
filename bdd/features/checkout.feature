Feature: Checkout
  As a shopper on the LambdaTest E-Commerce Playground
  I want to complete the checkout process
  So that I can place an order for the products in my cart

  # Scenarios below are derived from Manual_Test_Cases.xlsx > "Checkout Process" section
  # (e.g. "Guest Checkout with Valid Data")

  Background:
    Given the user has at least one product in the cart
    And the user proceeds to checkout

  Scenario: Successful guest checkout with valid data
    # Source: "Guest Checkout with Valid Data"
    Given the user chooses to check out as a guest
    When the user enters valid billing and shipping details
    And the user selects a valid payment method
    And the user confirms the order
    Then the order should be placed successfully
    And an order confirmation with an order number should be displayed

  Scenario: Checkout fails when required billing details are missing
    Given the user chooses to check out as a guest
    When the user leaves a required billing field empty
    And the user attempts to confirm the order
    Then a validation error should be displayed
    And the order should not be placed

  Scenario: Registered customer completes checkout using a saved address
    Given the user is logged in with a saved address
    When the user selects the saved address at checkout
    And the user confirms the order
    Then the order should be placed successfully using the saved address

  Scenario: Checkout displays an accurate order summary before confirmation
    When the user reaches the order review step
    Then the displayed subtotal, shipping cost, and total should match the cart contents

  Scenario: Checkout fails with an unselected payment method
    When the user reaches the payment step without selecting a payment method
    And the user attempts to confirm the order
    Then a "please select a payment method" validation message should be displayed
