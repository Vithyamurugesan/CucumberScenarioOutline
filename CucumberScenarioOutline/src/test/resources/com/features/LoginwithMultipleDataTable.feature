Feature: Login with invalid data -data table with header and multiple data table  

Description:
        This feature is for implement the invalid data using the multiple data table 

@Multiple_InvalidDataTable
Scenario: login with invalid credentials using the multiple data table 
      Given the user is on the home page and the user click the login link 
      Then user enter invalid data and login will unsuccessfull
     | username        | password | errormsg                              |
     | vithya          | 12       | Wrong password.                       |
     |                 | 1234     | Please fill out Username and Password.|

    


