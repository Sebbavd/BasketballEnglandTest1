Feature: Test of BbEngland register page

  Scenario Outline: Create a valid registration
    Given I open this browser "<browser>"
    And I open registration website "C:\\Users\\avdic\\Downloads\\Register\\Register.html"
    When I register valid information
    Then my account is successfully registered

    Examples:
    |browser|
    |edge   |
    |chrome |
    |firefox|

  Scenario Outline: Test with false inputs
    Given I open this browser "chrome"
    And I open registration website "C:\\Users\\avdic\\Downloads\\Register\\Register.html"
    When I enter values in "<lastname>" "<confirmPass>" "<terms>"
    Then I will receive this error "<errorField>"

    Examples:
    |lastname   |confirmPass  |terms|errorField      |
    |           |Hej1234      |Yes  |Surname         |
    |Avdic      |Wrong123     |Yes  |ConfirmPassword |
    |Avdic      |Hej1234      |     |TermsAccept     |