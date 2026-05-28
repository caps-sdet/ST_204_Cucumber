Feature: Bill Payment Functionality

  Background:
    Given Navigate to Parabank
    And User register and logs in via helper

    Scenario: Electricity Bill Payment
      When  User navigates to Bill Pay page
      And User enters bill information for Electricity
      And User click to Send Payment button on the Dialog Content
      Then User should be pay successfully