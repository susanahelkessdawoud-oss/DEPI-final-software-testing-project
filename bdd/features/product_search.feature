Feature: Product Search
  As a shopper on the LambdaTest E-Commerce Playground
  I want to search for products
  So that I can quickly find items I'm interested in buying

  # Scenarios below are derived from Manual_Test_Cases.xlsx > "homepage" sheet (search-related cases)
  # and the search-related cases in API_Test_Cases.xlsx (searchProduct endpoint)

  Background:
    Given the user is on the home page

  Scenario: Search returns matching results for a valid keyword
    When the user enters a valid product keyword in the search box
    And the user clicks the search icon/button
    Then a list of products matching the keyword should be displayed

  Scenario: Search returns no results for a keyword with no matches
    When the user enters a keyword that matches no products
    And the user clicks the search icon/button
    Then a "no products found" message should be displayed

  Scenario: Search box rejects an empty search
    When the user leaves the search box empty
    And the user clicks the search icon/button
    Then the user should either remain on the current page or see all products, with no error

  Scenario: Search is case-insensitive
    When the user enters a valid product keyword in mixed case
    And the user clicks the search icon/button
    Then the results should be the same as searching with the lowercase version of the keyword

  Scenario: Search results can be filtered by category
    Given the user has performed a product search
    When the user applies a category filter to the search results
    Then only products belonging to that category should remain in the results
