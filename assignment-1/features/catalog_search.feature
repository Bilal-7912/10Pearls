Feature: Catalog Browsing and Book Search

  # Linked to FR-03 & US-03
  @smoke @regression
  Scenario: Browse catalog by category and sort results by price
    Given the user is on the bookstore catalog page
    When the user selects the "Technology" category
    And chooses the "Price: Low to High" sort option
    Then the system should display paginated books in the "Technology" category
    And list the books in ascending order of price

  # Linked to FR-04 & US-03
  @smoke @regression
  Scenario: Search for a book by title
    Given the user is on the bookstore homepage
    When the user enters "Clean Code" into the search bar
    And clicks the "Search" button
    Then the system should display a list of books matching "Clean Code"
    And each result should show the book title, author, and price

  # Linked to FR-04 & US-03
  @regression @negative
  Scenario: Search for a non-existent book
    Given the user is on the bookstore homepage
    When the user enters "NonExistentBookXYZ123" into the search bar
    And clicks the "Search" button
    Then the system should display a "No books found matching your search" message

  # Linked to FR-05 & US-04
  @smoke @regression
  Scenario: View complete book details page
    Given the user is viewing search results containing "Clean Code"
    When the user clicks on the book "Clean Code"
    Then the system should open the book detail page
    And display the title, author, cover image, synopsis, ISBN, publication date, price, stock status, and user ratings
