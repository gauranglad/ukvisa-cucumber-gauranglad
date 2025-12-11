Feature: User should verify coming to UK with partner for work  and stay
  In order to verify coming to UK with partner for work and stay
  As a User
  I want to verify coming to UK with partner for work and stay

  @sanity
  Scenario: User should verify coming to UK for work and stay
    Given I am on homepage
    When I click on start button
    And I select nationality as "Colombia"
    And I click on continue button
    And I select reason of visit UK with partner
    And I click on continue button
    And I select uk immigration status
    And I click on continue button
    Then I should verify message "You’ll need a visa to join your family or partner in the UK"
