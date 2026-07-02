@tag
Feature: Login
  I want to use this template to check Login Feature

  @tag1
  Scenario: Check Login with valid credentials
   Given i open browser with url "http://flights.qedgetech.com"
	 Then i should see login page   
	 When i enter username as "shiva321@gmail.com"
	 And i enter login password as "demo123"
	 And i click signin
	 Then i should see user dashboard
	 When i click logout
	 Then i should see login page
	 When i close browser  

  @tag2
  Scenario Outline: Check Login with invalid credentials
   Given i open browser with url "http://flights.qedgetech.com"
	 Then i should see login page   
	 When i enter username as "<username>"
	 And i enter login password as "<password>"
	 And i click signin
	 Then i should see error message
	 When i close browser
	
	Examples:
	|username|password|
	|kiranmai@gmail.com|xyz|
	|abc@gmail.com|demo123|
	|abc@gmail.com|xyz|
	
	 
