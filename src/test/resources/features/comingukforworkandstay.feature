Feature: User should verify coming to UK for work and stay
  In order to verify coming to UK for work and stay
  As a User
  I want to verify coming to UK for work and stay

  @sanity
  Scenario: User should verify coming to UK for work and stay
    Given I am on homepage
    When I click on start button
    And I select nationality as "Chile"
    And I click on continue button
    And I select reason of visit
    And I click on continue button
    And I select intended stay duration
    And I click on continue button
    And I select work type
    And I click on continue button
    Then I should see coming to UK for work and stay message