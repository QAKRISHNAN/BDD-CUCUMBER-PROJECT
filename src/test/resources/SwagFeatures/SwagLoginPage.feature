Feature: Login Functionality

  Scenario Outline: Login Test
    Given The user is on the login page
    When The user enters a valid username "<username>" valid password "<password>"
    And The user clicks the login button
    Then The user should be redirected to the dashboard

    Examples:
      | username        | password      |
      | standard_user  | secret_sauce |
      | standard_user   | gsdfgsg |
      | gdfggf | secret_sauce |
      | sdgdfsghdf  | fhdfhdf |
      | standard_user   |  |
      | gdfggf |  |
