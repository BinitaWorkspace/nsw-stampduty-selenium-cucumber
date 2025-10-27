Feature: Check motor vehicle stamp duty (Service NSW)

  Scenario: Verify the stamp duty calculator popup
    Given I open the Service NSW stamp duty page
    When I click the Check online button
    Then I should be on the calculator page
    When I select Yes and enter amount "45000"
    And I click the calculate button
    Then I should see a popup and assert the values