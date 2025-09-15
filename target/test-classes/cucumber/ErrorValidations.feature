
@tag
Feature: Error validation
	I want to use this template for my feature file
	
	
	@ErrorValidation
	Scenario Outline: Negative Test of incorrect credentials
	Given I landed on Ecommerce Page
	When Logged in with username  <name> and <password>
	Then "Incorrect email or password" message is displayed 
	
	Examples:
		| name 					 | password 	| 
		| nimzrajaguru@gmail.com | nimz1234K$ui	| 
	    
	    