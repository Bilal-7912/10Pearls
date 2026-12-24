Feature: Customer Account Management

  # Linked to FR-09 & US-08
  @regression
  Scenario: Update saved shipping address in profile
    Given the registered user is logged in and on the "Account Profile" page
    When the user updates their shipping address and clicks "Save Changes"
    Then the system should save the updated address
    And display the confirmation message "Profile updated successfully"

  # Linked to FR-08, FR-09 & US-08
  @regression
  Scenario: View past order history and status
    Given the registered user has at least 1 completed order
    When the user navigates to the "Order History" page
    Then the system should list past orders with Order ID, order date, total amount, and fulfillment status

