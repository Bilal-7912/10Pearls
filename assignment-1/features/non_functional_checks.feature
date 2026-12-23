Feature: Non-Functional Quality Verification

  # Linked to NFR-01
  @nfr @performance
  Scenario: Homepage and book search respond within target latency
    Given the bookstore application is running under normal load
    When the user loads the homepage and performs a title search for "Clean Code"
    Then both the homepage and search results should finish loading within 2 seconds

  # Linked to NFR-02
  @nfr @security
  Scenario: Enforce HTTPS transport and masked password input
    Given a user navigates to the bookstore login page
    Then the connection should use HTTPS over TLS 1.3
    And the password input field should mask entered characters
    And stored credentials should never be exposed in plain text in API responses

  # Linked to NFR-03 & NFR-05
  @nfr @scalability @availability
  Scenario: Health endpoint remains available under peak concurrent load
    Given the bookstore is handling up to 5,000 simulated concurrent users
    When synthetic monitoring checks the application health endpoint
    Then the service should return HTTP 200 OK within SLA thresholds without unhandled errors

  # Linked to NFR-04
  @nfr @accessibility
  Scenario: Keyboard navigation and accessible book cover labels
    Given a user opens the bookstore catalog page using keyboard-only navigation
    When the user tabs through navigation links, search input, and book cards
    Then every interactive control should have a visible focus indicator
    And every book cover image should include descriptive alt text compliant with WCAG 2.1 AA

