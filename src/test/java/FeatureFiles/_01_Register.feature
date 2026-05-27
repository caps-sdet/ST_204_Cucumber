Feature: Parabank Register Functionality

  Background:
    Given Navigate to Parabank

  Scenario: User Registration
    And Click register button on the LeftNav
    And Fill in the required fields ont the DialogContent
    When Click register button on the DialogContent
    Then User sould registered successfully
    And Click logout button on the LeftNav


