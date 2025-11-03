
Feature: Login Feature
 

 
  Scenario: Validating Login Functionality with Valid user credentials
    Given User is at login page
    And user having valid email and password
    When user clicked on signin button
    Then Validate user is at my account page
   


