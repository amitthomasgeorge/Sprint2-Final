Feature: Search Product

  @LoginReq
  Scenario Outline: Search for items
    Given launch the website with Logged Account 
    When click on the search and search for "<name>"
    Then Products appears "<name>"
    Examples: 
      | name  |
      | shirt |
      | shoes |
