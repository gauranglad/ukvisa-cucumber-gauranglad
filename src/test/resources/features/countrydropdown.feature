Feature: User should show country dropdown list
  In order to verify country dropdown list
  As a User
  I want to verify country dropdown list is displayed

  @sanity
  Scenario: Verify the following country available in country dropdown list
    Given I am on homepage
    When I click on start button
    Then I can see following country into dropdown
      | albania                  |
      | bhutan                   |
      | british-protected-person |
      | haiti                    |
      | kazakhstan               |
      | mozambique               |
      | norway                   |
      | portugal                 |
      | russia                   |
      | zambia                   |