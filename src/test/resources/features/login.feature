@ui
Feature: Login

  Scenario: Successful login
    Given I am on the login page
    When I login using data from Excel row 1
    Then I should see the secure area dashboard