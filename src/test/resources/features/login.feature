Feature: Login Functionality

  @severity=critical
  Scenario: Successful Login
    Given I am on the login page
    When I login with valid credentials "standard_user" and "secret_sauce"
    Then I should see the products page
