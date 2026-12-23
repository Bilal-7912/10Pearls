Feature: User Authentication

  # Linked to FR-01 & US-01
  @smoke @regression
  Scenario: Successful new user registration
    Given the user is on the bookstore registration page
    When the user enters a valid full name, an unregistered email address, and a strong password
    And the user clicks the "Register" button
    Then the system should create the user account
    And redirect the user to the login page with a "Registration successful" message

  # Linked to FR-02 & US-02
  @smoke @regression
  Scenario: Successful login with valid credentials
    Given the user is on the bookstore login page
    When the user enters a registered email address and the correct password
    And the user clicks the "Login" button
    Then the system should authenticate the user
    And redirect the user to the homepage with an active session

  # Linked to FR-02 & US-02
  @regression @negative
  Scenario: Login failure with invalid credentials
    Given the user is on the bookstore login page
    When the user enters a registered email address and an incorrect password
    And the user clicks the "Login" button
    Then the system should deny access
    And display the error message "Invalid email or password"

  # Linked to FR-02 & US-02
  @regression @negative @security
  Scenario: Account lockout after 5 consecutive failed login attempts
    Given a registered user is on the bookstore login page
    When the user submits an incorrect password 5 consecutive times
    Then the system should temporarily lock the account
    And display the error message "Account temporarily locked. Please try again later or reset your password."

  # Linked to FR-02 & US-02
  @regression
  Scenario: Password reset request for a registered user
    Given the user is on the "Forgot Password" page
    When the user enters a registered email address and clicks "Send Reset Link"
    Then the system should send a password reset link to that email address
    And display the confirmation message "If an account exists for this email, a reset link has been sent."
