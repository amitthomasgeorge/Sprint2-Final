Feature: Wishlist Functionality

  @LoginReq
  Scenario: Adding product to wishlist
    Given Logged in website
    When search for product "<name>"
    When click on the wishlist icon
    Then added to wishlist

    Examples: 
      | name  |
      | shirt |
      | shoes |
