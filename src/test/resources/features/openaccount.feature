Feature: Open Account
Scenario: Open new account
 When user logs in with "john" and "demo"
 And user opens a new account
 Then account should be opened successfully