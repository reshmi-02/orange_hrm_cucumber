Feature: As a user i want to login the orange hrm page 
 
 Scenario: As a user i want to login the orange hrm page with valid credencials
 Given user launches the orangehrm page in the browser 
 When user enter the username in the orangehrm page username field 
 And user enter the password in the orangehrm page password field 
 And user click on the orangehrm page login button 
 Then user should see the orangehrm page dashboard 