Feature: crm-project manager login page validation

  Scenario: Login validation
    When the user enters username "<username>" and password "<password>"
    Then clicks the login button

    Examples:
      | username                     | password    | result                              |
      | dhineshkumar.kiaq@gmail.com  | Dhinesh@123 | Login Successfully                  |
      | asdfghjhgfdsd.kiaq@gmail.com | Dhinesh@123 | Invalid Username                    |
      | dhineshkumar.kiaq@gmail.com  | asdfg123    | Invalid password                    |
      |                              | Dhinesh@123 | User name is Required               |
      | dhineshkumar.kiaq@gmail.com  |             | Password is Required                |
      |                              |             | User name and password are Required |
      | dhineshkumar.kiaq@gmail.com  | Dhinesh@123 | Login Successfully                  |

  Scenario: verify login with valid credintial
    Given user should navigate to the application
    When User enter valid email "dhineshkumar.kiaq@gmail.com"
    And User enter valid password "Dhinesh@123"
    And user click on the login button
    Then user should logged succesfully

  Scenario: user is on the cuStomer relationship management page
    And user click on the payements option
    And user click on the search option
    And user enter the valid alphabets "ser"
    And user click the omega services eye icon option
    And user click add follow up button
    And user click the calender option
    And user enter the valid date
    And user click the notes bar
    And user enter the valid notes "Create an Object"
    And  user click the cancel button
    Then user click the close button1

  

  Scenario: user should navigate to the supports button
    When user click on the support button
    And  user click on open cart
    And user click on the in progress cart and resolved cart
    And user click on the high priority cart
    And user click on the search icon and enter the valid name
    And user click the all status dropdown button
    And user click the open dropdown button and in progress button
    Then user click the onhold dropdoen button and resolved button
    
    Scenario: user should navigate to the reports module
    When user click on the reports button 
    And user click on the leads option 
    And user click on the sales option 
    And user click on the supports option 
    And user click on the team option 

