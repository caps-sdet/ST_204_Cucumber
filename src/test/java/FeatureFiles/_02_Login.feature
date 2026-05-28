# Sayta get
# Login melumatlarini daxil et (username: emily.carter , pass: emily1234)
# Daxil olduqdan sonra login oldugunu dogrulamaq (Assert)
Feature: Login Functionallity

  Background:
    Given Navigate to Parabank
    And Click register button on the LeftNav
    And Fill in the required fields ont the DialogContent
    When Click register button on the DialogContent
    Then User sould registered successfully
    And Click logout button on the LeftNav

  Scenario: Login with valid username and password
    Given Navigate to Parabank
    When Enter username password and click button
    Then User should login successfully

