Feature: Transfer Funds
Scenario: Transfer funds
 When user logs in with "john" and "demo"
 And user transfers "100"
 Then fund transfer should be successful