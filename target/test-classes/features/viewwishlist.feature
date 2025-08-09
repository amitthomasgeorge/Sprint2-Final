Feature: View wishlist

  @LoginReq
  Scenario: View products in the wishlist
    Given open Logged in website
    When click on the wishlist icon in the homepage
    Then displays the products
