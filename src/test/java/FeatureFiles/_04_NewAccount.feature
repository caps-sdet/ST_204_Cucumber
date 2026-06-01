Feature: New Account Creation

  Background:
    Given Navigate to Parabank
    And User register and logs in via helper

    Scenario Outline: Open New Account (Checking / Saving)
      And Click on the Elmenet in LeftNav
        | openNewAccount |
      When User select type element from Dialog
        | accountTypeDwopDown | <accountType> |
      Then Minimum Account Message Should be Displayed
        | minimum |
      And Click on the element in Dialog
        | btnNewAccount |
      Then New Account Message Should be Displayed
        | Opened |
      Examples:
        | accountType |
        | 0 |
        | 1 |
