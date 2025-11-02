Feature:SwagLabs Login Page
Scenario:Valid UserName and Password
Given User is on SwagLabs Login Page
When User enters valid "standard_user" and valid "secret_sauce"
And Clicks on Login Button 
Then User should be logged in successfully
