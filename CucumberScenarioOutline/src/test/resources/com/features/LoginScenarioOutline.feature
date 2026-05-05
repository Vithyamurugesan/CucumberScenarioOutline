Feature: Login with invalid data 

Description:
        This feature is for implement the invalid data

@InvalidData
Scenario Outline:login with invalid credentials
      Given the user is on the home page
      And the user click the login link 
      When the user enter username as "<username>" and password as "<password>" and click the login button
      Then user should be able to see the error message as "<errormsg>"
      
Examples:
     | username        | password | errormsg                              |
     | vithya          | 12       | Wrong password.                       |
     |                 | 1234     | Please fill out Username and Password.|
     | vithyamurugesan |          | Please fill out Username and Password.|
     | unknown         | 12       | User does not exist.                  | 
    


