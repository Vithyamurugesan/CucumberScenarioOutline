Feature: Login with valid data using data table

Description:
        This feature is for implement the valid data

@ValidDataTable
Scenario:login with ValidDataTable
      Given the user is on the home page and the user click the login link 
      When the user enter valid credentials
         |vithyamurugesan | 1234 |
      And the user click login button
      Then user should be logged in successfully and user can see the Welcome username