Feature: Purchasing products from the DemoBlaze store
  As a store customer
  I want to add two products to the cart and finish the purchase
  So that I receive the confirmation of my order

  Scenario: Buy two products and complete the payment form
    Given the customer opens the DemoBlaze store
    When the customer adds "Samsung galaxy s6" and "Nokia lumia 1520" to the cart
    And the customer reviews the cart
    Then the cart should contain 2 products
    When the customer completes the purchase form with their details
    And the customer confirms the purchase
    Then they should see the confirmation message "Thank you for your purchase!"
