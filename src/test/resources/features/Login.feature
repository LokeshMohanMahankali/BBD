Feature: Login Functionality

Scenario: valid login
  Given user is on login page
  When user enter valid username and password
  And click on login button
  Then user should be navigated to the homepage.
  And  user close the broswer