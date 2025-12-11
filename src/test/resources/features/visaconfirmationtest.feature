Feature: User should verify visa confirmation message
  In order to ensure visa confirmation
  As a user
  I want to verify visa confirmation message is displayed correctly

  @sanity
  Scenario: User should verify visa confirmation message is displayed
    Given I am on homepage
    When I click on start button
    And I select nationality as "Australia"
    And I click on continue button
    And I select reason for visit
    And I click on continue button
    Then I should see visa confirmation message