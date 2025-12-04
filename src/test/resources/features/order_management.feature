Feature: Order Management

  Scenario: Create order with valid items
    Given a registered user
    When the user creates an order with items
    Then the order is created successfully with status "Created"

  Scenario: Prevent order creation with empty items
    Given a registered user
    When the user tries to create an order with no items
    Then an error message "Order must contain at least one item" is shown

  Scenario: Cancel sent order fails
    Given a user with an order status "Sent"
    When the user tries to cancel the order
    Then the cancellation should fail and status remains "Sent"
