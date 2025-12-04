Feature: Order lifecycle

  Scenario: Create and cancel order
    Given a registered user "Ivan"
    When the user creates an order with items "Book", "Pen"
    Then the order is created with status "Created"
    When the user cancels the order
    Then the order status becomes "Cancelled"

  Scenario: Fail to create order without items
    Given a registered user "Ivan"
    When the user creates an order with no items
    Then the system returns an error "Order must contain at least one item"
