Feature: Test Practice Test Login

/* only given be used in the background*/

  Background: 
    Given Open Practice Test in browser

  Scenario: To Validate login with valid data
    When Enter Valid user name as "student"
    When Enter Valid password as "Password123"
    And Click on Login button
    Then Home page should display

  Scenario: To Validate login with Invalid data
    When Enter Invalid user name as "basvaraj"
    When Enter invalid password as "basvaraj123"
    And Click on Submit button
    Then error message should display
