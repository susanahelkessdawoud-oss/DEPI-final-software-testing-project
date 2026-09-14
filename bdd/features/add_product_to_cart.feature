Feature: Add Product to Cart
  As a shopper on the LambdaTest E-Commerce Playground
  I want to add products to my cart
  So that I can purchase them later

  # Scenarios below are derived from Manual_Test_Cases.xlsx > "Cart" sheet (Add to Cart cases)
  # and the related bug in Bug_Reports.xlsx regarding out-of-stock products.

  Background:
    Given the user is viewing a product on the storefront

  Scenario: Successfully add an in-stock product to the cart
    Given the product is in stock
    When the user selects a valid quantity
    And the user clicks "Add to Cart"
    Then a confirmation message should be displayed
    And the cart item count should increase by the selected quantity

  Scenario: Add multiple different products to the cart
    Given the user has already added one product to the cart
    When the user adds a second, different product to the cart
    Then the cart should contain both products with their correct quantities

  Scenario: Attempt to add an out-of-stock product to the cart
    # Related to the logged bug: "Add Out of Stock Product to Cart" (e.g. Nikon D300)
    Given the product is marked "Out of Stock"
    When the user clicks "Add to Cart"
    Then the system should prevent the item from being added
    # NOTE: current logged behavior is a defect - the item is added despite being out of stock.
    # This scenario documents the EXPECTED behavior per the test plan, not the current actual behavior.

  Scenario: Add a product with an invalid (zero or negative) quantity
    Given the product is in stock
    When the user enters a quantity of zero or a negative number
    And the user clicks "Add to Cart"
    Then a validation error should be displayed and the item should not be added

  Scenario: Add a product with a quantity exceeding available stock
    Given the product has limited stock remaining
    When the user enters a quantity greater than the available stock
    And the user clicks "Add to Cart"
    Then a stock-limit warning should be displayed
