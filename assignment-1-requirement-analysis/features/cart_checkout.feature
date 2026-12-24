Feature: Shopping Cart and Checkout

  # Linked to FR-06 & US-05
  @smoke @regression
  Scenario: Add an in-stock book to the shopping cart
    Given the user is viewing the detail page of an in-stock book priced at "$25.00"
    When the user clicks the "Add to Cart" button
    Then the shopping cart icon counter should increment by 1
    And the book should appear in the shopping cart with a subtotal of "$25.00"

  # Linked to FR-06 & US-05
  @regression
  Scenario: Update item quantity in the shopping cart
    Given the user has 1 copy of a "$25.00" book in the shopping cart
    And the user is on the shopping cart page
    When the user changes the item quantity to 3
    Then the cart item count should update to 3
    And the cart subtotal should recalculate to "$75.00"

  # Linked to FR-06 & US-05
  @regression @negative
  Scenario: Attempt to add an out-of-stock book to the shopping cart
    Given the user is viewing the detail page of a book marked "Out of Stock"
    When the user inspects the purchase action
    Then the "Add to Cart" button should be disabled
    And the page should display "Currently unavailable"

  # Linked to FR-06 & US-06
  @regression
  Scenario: Remove an item from the shopping cart
    Given the user has 1 book in their shopping cart
    And the user is on the shopping cart page
    When the user clicks the "Remove" button next to the book
    Then the book should be removed from the cart
    And the cart should display "Your cart is empty" with a total of "$0.00"

  # Linked to FR-07, FR-08 & US-07, US-08
  @smoke @regression
  Scenario: Complete checkout with a valid payment method
    Given the logged-in user has at least 1 book in their shopping cart
    And the user is on the checkout page
    When the user enters a valid shipping address and valid credit card details
    And clicks the "Place Order" button
    Then the payment should be processed successfully
    And the system should display an Order Confirmation page with a unique Order ID
    And send a confirmation email to the user's registered email address

  # Linked to FR-07 & US-07
  @regression @negative
  Scenario: Checkout failure with a declined payment method
    Given the logged-in user has at least 1 book in their shopping cart
    And the user is on the checkout page
    When the user enters a valid shipping address and declined credit card details
    And clicks the "Place Order" button
    Then the payment should be rejected by the gateway
    And the system should display the error message "Payment declined. Please try another payment method."
    And no order should be created
