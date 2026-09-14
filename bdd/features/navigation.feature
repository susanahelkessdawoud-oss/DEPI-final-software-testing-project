Feature: Navigation
  As a visitor to the LambdaTest E-Commerce Playground
  I want to navigate the site's menus and links
  So that I can find products, categories, and informational pages easily

  # Scenarios below are derived from Manual_Test_Cases.xlsx > "homepage" sheet
  # (navigation, top menu, and footer links)

  Background:
    Given the user is on the home page

  Scenario: Top navigation menu displays all expected categories
    Then the top navigation should display the categories defined for the store
    # e.g. Desktops, Laptops & Notebooks, Components, Tablets, Software, Phones & PDAs, Cameras, MP3 Players

  Scenario: Navigating to a category from the top menu
    When the user clicks a category in the top navigation menu
    Then the corresponding category listing page should be displayed

  Scenario: Navigating using a sub-category link
    Given a top navigation category has sub-categories
    When the user hovers over the category and clicks a sub-category
    Then the corresponding sub-category listing page should be displayed

  Scenario: Clicking the site logo returns the user to the home page
    Given the user is on any page other than the home page
    When the user clicks the site logo
    Then the user should be returned to the home page

  Scenario: Footer informational links are reachable
    When the user clicks a footer link such as "About Us", "Delivery Information", or "Contact Us"
    Then the corresponding informational page should load without error

  Scenario: Breadcrumb navigation reflects the current page location
    Given the user has navigated into a category or product page
    Then the breadcrumb trail should accurately reflect the navigation path taken
