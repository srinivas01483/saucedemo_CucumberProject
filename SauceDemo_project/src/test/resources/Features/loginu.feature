
Feature: as a user of Applicateion logged into the application

@firsttestcase
  Scenario: user loggen in with valid credentials
    Given user has launched url "https://www.saucedemo.com/"
    When user has entered Credentials
      | UserName      | Password     |
      | standard_user | secret_sauce |
      
      
    And click on login button
    Then user able to see the dashboard page "Products"
@first
 Scenario: user loggen in with valid credentials
    Given user has launched url "https://www.saucedemo.com/"
    When user has entered Credentials
      | UserName      | Password     |
      | standard_user | standard |
      
    And click on login button
    Then user able to see the dashboard page "Products"
