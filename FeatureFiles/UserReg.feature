@tag
Feature: New User Registration
  I want to use this template to check New User Registration Feature

  @tag1
  Scenario: Check New User Registration with valid inputs
	 Given i open browser with url "http://flights.qedgetech.com"
	 Then i should see login page
	 When i click register link
	 Then i should see new user registration page
	 When i enter name as "Shiva"
	 And  i enter contact number as "9666328439"
	 And i enter email id as "ravi321@gmail.com"
	 And i enter password as "demo123"
	 And i select gender as "Male"
	 And i enter dob as "05-10-1995"
	 And i accept privacy policy
	 And i click register  
	 Then i should see user registration successful
	 And i should see homepage
	 When i close browser
