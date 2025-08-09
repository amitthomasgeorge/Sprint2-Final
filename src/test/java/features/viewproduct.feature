Feature: View Product
  @LoginReq
  Scenario: Select product and add to wishlist
    Given Loggedin website 
    When search for "<name>"
    When click on the second product and add to wishlist and cart
    Then added successfully

    Examples: 
      | name  |
      | shirt |
      | jeans |