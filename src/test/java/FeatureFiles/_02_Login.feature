# Sayta get
# Login melumatlarini daxil et (username: emily.carter , pass: emily1234)
# Daxil olduqdan sonra login oldugunu dogrulamaq (Assert)
Feature: Login Functionallity

  Scenario: Login with valid username and password
    Given Navigate to Parabank
    When Enter username password and click button
    Then User should login successfully

