Feature: Cart Management
  As a shopper on the LambdaTest E-Commerce Playground
  I want to view and modify the contents of my cart
  So that my order reflects exactly what I intend to buy

  # Scenarios below are derived from Manual_Test_Cases.xlsx > "Cart" sheet
  # and the related bug in Bug_Reports.xlsx regarding updating quantity to zero.

  Background:
    Given the user has at least one product in the cart
    And the user navigates to the cart page

  Scenario: View cart contents
    When the user opens the cart page
    Then all previously added products should be listed with correct name, price, and quantity
    And the cart subtotal should equal the sum of all line item totals

  Scenario: Update the quantity of an item in the cart
    When the user updates the quantity of a cart item to a valid new value
    And the user clicks "Update"
    Then the cart should reflect the new quantity
    And the subtotal should recalculate correctly

  Scenario: Update the quantity of a cart item to zero
    # Related to the logged bug: "Update Quantity to Zero in Cart" - item was not removed
    When the user updates the quantity of a cart item to zero
    And the user clicks "Update"
    Then the item should be removed from the cart
    # NOTE: documents EXPECTED behavior; current logged actual behavior is a defect
    # where the item remains in the cart with quantity zero.

  Scenario: Remove an item from the cart
    When the user clicks the "Remove" icon for a cart item
    Then that item should no longer appear in the cart
    And the subtotal should update to exclude the removed item

  Scenario: Apply a valid coupon code to the cart
    When the user enters a valid coupon code
    And the user clicks "Apply Coupon"
    Then the discount should be applied and reflected in the cart total

  Scenario: Apply an invalid coupon code to the cart
    When the user enters an invalid or expired coupon code
    And the user clicks "Apply Coupon"
    Then an error message should be displayed and the total should remain unchanged
