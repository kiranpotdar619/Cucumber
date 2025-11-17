Feature: Instagram Login 

  Scenario: Successful login with valid credentials
    Given I am on the instagram login page
    When I enter username "kiranpsf" and password "k"
    And I click on login button
    Then I should be redirected to instagram homepage