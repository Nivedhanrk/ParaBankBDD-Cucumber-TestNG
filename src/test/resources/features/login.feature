Feature: Login
 
Scenario: Login with valid credentials
 
  When user logs in with "john" and "demo"
 
  Then login should be successful
 