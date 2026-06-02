Feature: Extent Report Demo

  Background:
    Given Navigate to Parabank
    And User register and logs in via helper

  Scenario: Report Demo scenario
    And Click on the Elmenet in LeftNav
      | openNewAccount |
    When User select type element from Dialog
      | accountTypeDwopDown | 0 |
    Then Minimum Account Message Should be Displayed
      | minimum |
    And Click on the element in Dialog
      | btnNewAccount |
    Then New Account Message Should be Displayed
      | Closed |