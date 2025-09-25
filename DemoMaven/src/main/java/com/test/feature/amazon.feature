Feature: Add an item to the cart

  Background: 
    Given I launch the amazon application

  Scenario: Search and add a product to the cart
    When I search for the product
    And I select the first product from the search result
    And I switch to the product detailed page
    And I click on the Add To cart button
    Then the product should be added to the cart
